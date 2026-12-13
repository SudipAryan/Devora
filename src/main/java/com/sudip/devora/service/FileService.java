package com.sudip.devora.service;

import com.sudip.devora.dto.project.FileContentResponse;
import com.sudip.devora.dto.project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long projectId, Long userId);

    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}
