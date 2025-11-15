package com.example.linhkien_store.service.impl;

import com.example.linhkien_store.service.FileService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileServiceImpl implements FileService {
  public String uploadImage(String path, MultipartFile file) throws IOException {
    String originalFileName = file.getOriginalFilename();
    String randomId = UUID.randomUUID().toString();
    String fileName = randomId.concat(originalFileName.substring(originalFileName.lastIndexOf('.')));
    String filePath = path + path + File.separator;
    File folder = new File(path);
    if (!folder.exists())
      folder.mkdir(); 
    Files.copy(file.getInputStream(), Paths.get(filePath, new String[0]), new java.nio.file.CopyOption[0]);
    return fileName;
  }
  
  public InputStream getResource(String path, String fileName) throws FileNotFoundException {
    String filePath = path + path + File.separator;
    InputStream inputStream = new FileInputStream(filePath);
    return inputStream;
  }
}
