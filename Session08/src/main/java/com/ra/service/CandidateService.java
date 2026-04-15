package com.ra.service;

import com.ra.model.dto.CandidateDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.UUID;

@Service
public class CandidateService {
    private final String UPLOAD_DIR = "uploads/";

    public Map<String, Object> apply(CandidateDTO candidate, MultipartFile cv) {
        if (cv.isEmpty() || cv == null) {
            throw new RuntimeException("CV là bắt buộc");
        }
        String original =  cv.getOriginalFilename();
        if (original == null || !original.toLowerCase().endsWith(".pdf")) {
            throw new RuntimeException("CV phải là PDF");
        }

        try{
            String fileName = "cv_" + UUID.randomUUID() + ".pdf";
            Path path =  Paths.get(UPLOAD_DIR + fileName);
            Files.createDirectories(path.getParent());
            Files.copy(cv.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

            return Map.of("message", "Ứng tuyển thành công",
                    "fileName", fileName,
                    "candidate", candidate);

        } catch (IOException e) {
            throw new RuntimeException("Lỗi lưu file CV");
        }

    }
}
