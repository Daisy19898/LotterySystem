package com.daisy.lotterysystem.service.impl;


import com.daisy.lotterysystem.controller.param.CreatePrizeParam;
import com.daisy.lotterysystem.controller.param.PageParam;
import com.daisy.lotterysystem.dao.dataobject.PrizeDO;
import com.daisy.lotterysystem.dao.mapper.PrizeMapper;
import com.daisy.lotterysystem.service.PictureService;
import com.daisy.lotterysystem.service.PrizeService;
import com.daisy.lotterysystem.service.dto.PageListDTO;
import com.daisy.lotterysystem.service.dto.PrizeDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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

    @Override
    public PageListDTO<PrizeDTO> findPrizeList(PageParam param) {

        // 设置总量
        int total = prizeMapper.count();


        //查询当前列
        List<PrizeDTO> prizeDTOList = new ArrayList<>();
        List<PrizeDO> prizeDOList = prizeMapper.selectPriceList(param.offSet(), param.getPageSize());

        for(PrizeDO prizeDO : prizeDOList){
            PrizeDTO prizeDTO = new PrizeDTO();
            prizeDTO.setPrizeId(prizeDO.getId());
            prizeDTO.setName(prizeDO.getName());
            prizeDTO.setImageUrl(prizeDO.getImageUrl());
            prizeDTO.setPrice(prizeDO.getPrice());
            prizeDTO.setDescription(prizeDO.getDescription());
            prizeDTOList.add(prizeDTO);
        }


        return new PageListDTO<>(total,prizeDTOList);
    }
}
