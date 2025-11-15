package com.example.linhkien_store.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.springframework.web.multipart.MultipartFile;

public interface FileService {
  String uploadImage(String paramString, MultipartFile paramMultipartFile) throws IOException;
  
  InputStream getResource(String paramString1, String paramString2) throws FileNotFoundException;
}
