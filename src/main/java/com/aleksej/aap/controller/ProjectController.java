package com.aleksej.aap.controller;

import com.aleksej.aap.model.Project;
import com.aleksej.aap.service.GitHubService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private static final Logger log = LoggerFactory.getLogger(ProjectController.class);
    private final GitHubService gitHubService;
    private final List<Project> projects = new CopyOnWriteArrayList<>();

    public ProjectController(GitHubService gitHubService) {
        this.gitHubService = gitHubService;
        // Инициализация тестовыми данными
        projects.add(new Project("CalculatorServlet", "CalculatorServlet", "Этот проект позволяет рассчитать Проценты." +
                "Когда начисленные проценты добавляются к основной сумме, " +
                " и в следующий период проценты начисляются уже на увеличенную сумму. ",
                "https://github.com/AleksejKorban/CalculatorServlet.git", "Java", 0,
                java.time.LocalDate.now(), Map.of("forks", 0, "issues", 0)));
        log.info("ProjectController initialized with {} default projects", projects.size());
    }

    @GetMapping
    public @ResponseBody List<Project> getAllProjects() {
        log.debug("Fetching all projects, current count: {}", projects.size());
        return projects;
    }

    @PostMapping
    public Project addProject(@RequestParam String repoUrl) throws IOException {
        log.info("Attempting to add project from repository: {}", repoUrl);
        try {
            Project project = gitHubService.getRepositoryInfo(repoUrl);
            projects.add(project);
            log.info("Successfully added project: {} (Stars: {})",
                    project.getTitle(), project.getStars());
            return project;
        } catch (IOException e) {
            log.error("Failed to add project from URL: {}. Error: {}", repoUrl, e.getMessage());
            throw e;
        }
    }
}