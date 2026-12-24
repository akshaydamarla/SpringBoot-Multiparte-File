package com.klu.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class FileService 
{

    private final String uploadDir = "/Users/akshaydamarla/Downloads/Uploads";

    public String uploadFile(MultipartFile file) throws IOException {

        File directory = new File(uploadDir);

        if (!directory.exists()) 
        {
            directory.mkdirs();
        }

        String filePath = uploadDir + file.getOriginalFilename();

        file.transferTo(new File(filePath));

        return file.getOriginalFilename();
    }
}