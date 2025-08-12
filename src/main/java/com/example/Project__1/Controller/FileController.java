package com.example.Project__1.Controller;

import com.example.Project__1.Entity.FileEntity;
import com.example.Project__1.Repository.FileRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/files")
//@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class FileController {

@Autowired
private FileRepository fileRepository;

    @PostMapping("/upload")
    public String uploadFiles(@RequestParam("files") List<MultipartFile> files) throws IOException {
        for (MultipartFile file : files) {
            FileEntity entity = new FileEntity();
            entity.setFileName(file.getOriginalFilename());
            entity.setFileType(file.getContentType());
            entity.setFileData(file.getBytes());
            fileRepository.save(entity);
        }
        return "Uploaded Successfully";
    }
}
