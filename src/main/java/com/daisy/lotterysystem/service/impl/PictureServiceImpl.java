package com.daisy.lotterysystem.service.impl;

import com.daisy.lotterysystem.common.errorcode.ServiceErrorCodeConstants;
import com.daisy.lotterysystem.common.exception.ServiceException;
import com.daisy.lotterysystem.service.PictureService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class PictureServiceImpl implements PictureService {

    @Value("${pic.local-path}")
    private String localPath;
    @Override
    public String savePicture(MultipartFile file){
        // 创建文件
        File dir = new File(localPath);
        if(!dir.exists()){
            dir.mkdirs();
        }

        // 创建所索引  aaa.jpg ---> xxx.jpg
        String filename = file.getOriginalFilename();
        assert filename != null;
        String suffix = filename.substring(filename.lastIndexOf("."));
        filename = UUID.randomUUID()+suffix;

        // 图片保存
        try {
            file.transferTo(new File(localPath+"/"+filename));
        } catch (IOException e) {
            throw new ServiceException(ServiceErrorCodeConstants.IMAGE_UPLOAD_ERROR);
        }




        return filename;
    }
}
