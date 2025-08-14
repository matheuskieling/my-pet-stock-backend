package com.br.my_pet_stock.business;

import com.br.my_pet_stock.security.jwt.CurrentUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class UploadService {

    @Autowired
    private CurrentUser currentUser;

    public Path uploadFile(MultipartFile file) throws IOException {
        Path uploadDir = Paths.get(System.getProperty("user.dir"), "my-pet-stock-upload");
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }
        String fileName = file.getOriginalFilename() != null ? file.getOriginalFilename() : "default-file";
        String path = currentUser.getId() + "_" + fileName;
        Path targetPath = uploadDir.resolve(path);
        Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
        return targetPath;
    }

    public void deleteFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        if (Files.exists(path)) {
            Files.delete(path);
        } else {
            throw new IOException("File not found: " + filePath);
        }
    }
}
