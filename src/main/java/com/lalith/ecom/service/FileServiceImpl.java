package com.lalith.ecom.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService{

    @Override
    public String uploadImage(String path, MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        //generate random id for file name
        String randimId = UUID.randomUUID().toString();
        String filename = randimId.concat(originalFilename.substring(originalFilename.lastIndexOf(".")));
        String filepath = path + File.separator + filename;

        //check if directory exists
        File folder = new File(path);
        if(!folder.exists()){
            folder.mkdir();
        }
        Files.copy(file.getInputStream(), Paths.get(filepath));


        try {
            file.transferTo(new java.io.File(filepath));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return filename;


    }
}
