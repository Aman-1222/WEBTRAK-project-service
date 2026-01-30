package com.example.project_service.service;

import com.example.project_service.entity.Project;
import com.example.project_service.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository repository;

    public Project create(Project project, String email) {
        project.setCreatedBy(email);
        project.setCreatedAt(LocalDateTime.now());
        return repository.save(project);
    }

    public List<Project> getAll() {
        return repository.findAll();
    }

    public Project getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
