package com.daisy.lotterysystem.controller;

import com.daisy.lotterysystem.common.pojo.CommonResult;
import com.daisy.lotterysystem.controller.param.CreatePrizeParam;
import com.daisy.lotterysystem.service.PictureService;
import com.daisy.lotterysystem.service.PrizeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Slf4j
@RestController
public class PrizeController {
    @Autowired
    PictureService pictureService;

    @Autowired
    PrizeService prizeService;


    @RequestMapping("/pic/upload")
    public String upLoad(MultipartFile file) throws IOException {
        return pictureService.savePicture(file);
    }

    /**
     * 创建奖品
     * @param param
     * @param picFile
     * @return
     */
    @RequestMapping("/prize/create")
    public CommonResult<Long> createPrize(@Validated @RequestPart("param") CreatePrizeParam param,
                                          @RequestPart("prizePic") MultipartFile picFile) throws IOException {
        log.info("createPrize param: {}", param);

        return CommonResult.success(
                prizeService.createPrize(param, picFile)
        ) ;
    }

}
