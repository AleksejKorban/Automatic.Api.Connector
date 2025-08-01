package com.aleksej.aap.service;
import com.aleksej.aap.model.Project;
import org.kohsuke.github.GHRepository;
import org.kohsuke.github.GitHub;
import org.kohsuke.github.GitHubBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Service;
@Service
public class GitHubService {
  private final GitHub gitHub;
    public GitHubService(@Value("${github.token}") String token) throws IOException {
      this.gitHub = new GitHubBuilder().withOAuthToken(token).build();
  }
  public Project getRepositoryInfo(String repoUrl) throws IOException {
      String[] parts = repoUrl.split("/");
      String repoName = parts[parts.length - 1];
      GHRepository repo = gitHub.getRepository(parts[parts.length-2] + "/" + repoName);
      return new Project(
              repo.getName(),
              repo.getName(),
              repo.getDescription(),
              repoUrl,
              "",
              repo.getStargazersCount(),
              repo.getUpdatedAt().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate(),
              Map.of("forks", repo.getForksCount(), "issues", repo.getOpenIssueCount())
      );
  }
}



