package com.sourleaf.S3DemoApplication.controller;

import com.sourleaf.S3DemoApplication.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class S3Controller {

    @Autowired
    private S3Service s3Service;


    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file){
        String status = s3Service.uploadFile(file);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/download/{foldername}/{filename}")
    public ResponseEntity<byte[]> download(@PathVariable String foldername,@PathVariable String filename){
        byte[] data = s3Service.downloadFile(foldername+"/"+filename);
        return ResponseEntity.ok()
                .header("Content-Type","image/png")
                .body(data);

    }
}
