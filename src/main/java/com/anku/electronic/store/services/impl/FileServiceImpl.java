package com.anku.electronic.store.services.impl;


import com.anku.electronic.store.exceptions.BadApiRequestException;
import com.anku.electronic.store.services.FileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;


@Service
public class FileServiceImpl implements FileService {

    private Logger logger= LoggerFactory.getLogger(FileServiceImpl.class);

    @Override
    public String uploadImage(MultipartFile file, String path) throws IOException {
        String originalFileName=file.getOriginalFilename();
        logger.info(" Original  File name : {}",originalFileName);
        String fileName=UUID.randomUUID().toString();
        String extension=originalFileName.substring(originalFileName.lastIndexOf('.'));
        String fileNameWithExtension=fileName+extension;
        // ✅ Force project root instead of JVM working dir
        String projectRoot = new File(".").getCanonicalPath();  // always gives project root
        String uploadDir = projectRoot + File.separator + path;
        String fullPathWithFileName=path+fileNameWithExtension;
        logger.info("Full path with filename : {}",fullPathWithFileName);
        String fullPathWithFileNames = uploadDir + File.separator + fileNameWithExtension;
        logger.info("Full path with filename : {}", fullPathWithFileNames);
        if(extension.equalsIgnoreCase(".jpg") || extension.equalsIgnoreCase(".jpeg")|| extension.equalsIgnoreCase(".png")){
            //file Save
            logger.info("FileName with Extension : {}",fileNameWithExtension);
            File folder = new File(uploadDir);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            logger.info("Full path with filenames : {}",fullPathWithFileNames);
            Files.copy(file.getInputStream(), Paths.get(fullPathWithFileNames));

            return fileNameWithExtension;
        }else{
            throw new BadApiRequestException("File with this "+ extension + "not allowed");
        }
    }

    @Override
    public InputStream getResource(String path, String name) throws FileNotFoundException {
        String fullPath=path+File.separator+name;
        InputStream inputstream=new FileInputStream(fullPath);
        return inputstream;
    }
}
