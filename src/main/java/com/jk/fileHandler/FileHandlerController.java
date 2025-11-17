package com.jk.fileHandler;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
public class FileHandlerController {

    Logger logger = LoggerFactory.getLogger(FileHandlerController.class);
    @Value("${fileHandler.upload-dir}")
    private String uploadDir;

    @GetMapping("/info")
    public String info() {
        return "FileHandlerController!";
    }

    @PostMapping("/saveLargeFile")
    public String saveLargeFileStream(@RequestParam("file") MultipartFile file) {
        try{
            if (file.isEmpty()) {
                logger.info("Received empty file upload request");
                return "File is empty";
            }
            Path targetPath = Paths.get(uploadDir, file.getOriginalFilename());
            logger.info("Saving file to: " + targetPath);
            byte[] buffer = new byte[8 * 1024 * 1024]; // 8MB buffer
            int bytesRead;
            int progress = 0;
            try (InputStream inputStream = file.getInputStream();
                 java.io.OutputStream outputStream = Files.newOutputStream(Paths.get(targetPath.toString()))) {
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                    progress += bytesRead/(1024*1024);
                    logger.info("Wrote " + progress + " MB to " + targetPath);
                }
            } catch (IOException e) {
                return "Error saving file: " + e.getMessage();
            }
            return "File saved successfully (stream): " + targetPath.toString();
        } catch (Exception e){
            logger.error("Exception in saveLargeFileStream: ", e);
            return "Error saving file: " + e.getMessage();
        }
    }

}
