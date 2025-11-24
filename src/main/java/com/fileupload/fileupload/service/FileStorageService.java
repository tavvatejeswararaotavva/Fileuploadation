package com.fileupload.fileupload.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileStorageService {
    private final Path fileStoragePath;
    public FileStorageService(@Value("${file.upload-dir}") String uploadDir){
        this.fileStoragePath= Paths.get(uploadDir).toAbsolutePath().normalize();
        try{
            Files.createDirectories(this.fileStoragePath);
        }catch (Exception e){
            throw new RuntimeException("error creating upload directory", e);
        }
    }
    public String storeFile(MultipartFile file){
        String filename = StringUtils.cleanPath(file.getOriginalFilename());
        Path targetLocation = this.fileStoragePath.resolve(filename);
        try {
            Files.copy(file.getInputStream(),targetLocation, StandardCopyOption.REPLACE_EXISTING);
            return filename;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public  Path getFilePath(String filename){
        return this.fileStoragePath.resolve(filename).normalize();
    }
}
