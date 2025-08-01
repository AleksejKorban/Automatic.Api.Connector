document.addEventListener('DOMContentLoaded', () => {
    const projectsContainer = document.getElementById('projects');
    const addBtn = document.getElementById('addBtn');
    const repoInput = document.getElementById('repoInput');

    // Загрузка проектов при старте
    fetchProjects();

    // Обработчик добавления проекта
    addBtn.addEventListener('click', async () => {
        const repoUrl = repoInput.value.trim();
        if (!repoUrl) return;

        try {
            const response = await fetch('/api/projects?repoUrl=' + encodeURIComponent(repoUrl), {
                method: 'POST'
            });

            if (!response.ok) throw new Error('Failed to add project');

            fetchProjects();
            repoInput.value = '';
        } catch (error) {
            console.error('Error:', error);
            alert('Error adding project');
        }
    });

    // Получение проектов с сервера
    async function fetchProjects() {
        try {
            const response = await fetch('/api/projects');
            const projects = await response.json();
            renderProjects(projects);
        } catch (error) {
            console.error('Error fetching projects:', error);
        }
    }

    // Отрисовка проектов
    function renderProjects(projects) {
        projectsContainer.innerHTML = projects.map(project => `
            <div class="project-card">
                <div class="card-header">
                    <h2 class="card-title">${project.title}</h2>
                    <div class="stars">⭐${project.stars}</div>
                </div>
                <div class="card-body">
                    <p class="card-description">${project.description || 'No description'}</p>
                    
                    ${project.techStack ? `
                    <div class="tech-stack">
                        ${project.techStack.split(',').map(tech => `
                            <span class="tech-tag">${tech.trim()}</span>
                        `).join('')}
                    </div>
                    ` : ''}
                    
                    <div class="stats">
                        ${Object.entries(project.stats || {}).map(([key, value]) => `
                            <div class="stat-item">
                                <span class="stat-label">${key}</span>
                                <span class="stat-value">${value}</span>
                            </div>
                        `).join('')}
                    </div>
                    
                    <a href="${project.repoUrl}" target="_blank" class="repo-link">View on GitHub</a>
                </div>
            </div>
        `).join('');
    }
});