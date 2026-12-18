package com.daisy.lotterysystem.service;

import com.daisy.lotterysystem.controller.param.CreatePrizeParam;
import com.daisy.lotterysystem.controller.param.PageParam;
import com.daisy.lotterysystem.service.dto.PageListDTO;
import com.daisy.lotterysystem.service.dto.PrizeDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public interface PrizeService {
    /**
     * 创建单个奖品
     * @param param 奖品属性
     * @param picFile 奖品图片
     * @return 奖品id
     */
    Long createPrize(CreatePrizeParam param, MultipartFile picFile) throws IOException;

    PageListDTO<PrizeDTO> findPrizeList(PageParam param);

}
