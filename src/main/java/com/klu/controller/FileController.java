package com.klu.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.klu.model.FileResponse;
import com.klu.service.FileService;

@RestController
@RequestMapping("/files")
public class FileController 
{

    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public FileResponse uploadFile(@RequestParam("file") MultipartFile file) throws IOException 
    {

        String fileName = fileService.uploadFile(file);

        return new FileResponse(fileName, "File uploaded successfully");
    }
}