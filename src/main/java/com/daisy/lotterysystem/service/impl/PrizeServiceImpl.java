package com.daisy.lotterysystem.service.impl;


import com.daisy.lotterysystem.controller.param.CreatePrizeParam;
import com.daisy.lotterysystem.dao.dataobject.PrizeDO;
import com.daisy.lotterysystem.dao.mapper.PrizeMapper;
import com.daisy.lotterysystem.service.PictureService;
import com.daisy.lotterysystem.service.PrizeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class PrizeServiceImpl implements PrizeService {
    @Autowired
    PictureService pictureService;
    @Autowired
    PrizeMapper prizeMapper;

    @Override
    public Long createPrize(CreatePrizeParam param, MultipartFile picFile) throws IOException {
        // 上传图片
        String filename = pictureService.savePicture(picFile);



        // 存库
        PrizeDO prizeDO = new PrizeDO();
        prizeDO.setName(param.getPrizeName());
        prizeDO.setImageUrl(filename);
        prizeDO.setPrice(param.getPrizePrice());
        prizeDO.setDescription(param.getPrizeDescription());

        prizeMapper.insert(prizeDO);


        return 0L;
    }
}
