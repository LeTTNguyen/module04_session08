package com.ra.controller;

import com.ra.service.IFileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {
    // Bài 3
//    private static final String UPLOAD_DIR = "uploads";
//    @PostMapping("/upload")
//    public ResponseEntity<String> uploadFile(@RequestParam("image") MultipartFile file){
//        try{
//            String fileName =  file.getOriginalFilename();
//            if(fileName == null || fileName.length() == 0){
//                return new ResponseEntity<>("File không hợp lệ", HttpStatus.BAD_REQUEST);
//            }
//            Path uploadPath =  Paths.get(UPLOAD_DIR);
//            if(!Files.exists(uploadPath)){
//                Files.createDirectories(uploadPath);
//            }
//            Path  filePath = uploadPath.resolve(fileName);
//            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
//            return new ResponseEntity<>("File uploaded "+ fileName ,HttpStatus.OK);
//        } catch (IOException e) {
//            e.printStackTrace();
//            return new ResponseEntity<>("File upload failed " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }

    //Bài 4
    @Autowired
    private IFileStorageService fileStorageService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file")  MultipartFile file){
        String fileName = fileStorageService.storeFile(file);
        return ResponseEntity.ok("Upload thành công file: " +  fileName);
    }
}
