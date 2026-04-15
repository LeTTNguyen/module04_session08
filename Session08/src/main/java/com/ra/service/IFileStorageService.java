package com.ra.service;

import org.springframework.web.multipart.MultipartFile;

public interface IFileStorageService {
    void init();
    String storeFile(MultipartFile file);
}
