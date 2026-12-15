package com.daisy.lotterysystem.service;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public interface PictureService {
    /**
     *
     * @param file 上传文件的工具类
     * @return 索引，用于定位图片，使用图片名字，需要具有唯一性
     */
    String savePicture(MultipartFile file) throws IOException;
}
