package com.sudip.devora.service;

import com.sudip.devora.dto.project.ProjectRequest;
import com.sudip.devora.dto.project.ProjectResponse;
import com.sudip.devora.dto.project.ProjectSummeryResponse;

import java.util.List;

public interface ProjectService {
    List<ProjectSummeryResponse> getUserProjects(Long userId);

    ProjectResponse getUserProjectById(Long id, Long userId);

    ProjectResponse createProject(ProjectRequest request, Long userId);

    ProjectResponse updateProject(Long id, ProjectRequest request, Long userId);

    void softDelete(Long id, Long userId);
}
