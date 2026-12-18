package com.daisy.lotterysystem.controller;

import com.daisy.lotterysystem.common.errorcode.ControllerErrorCodeConstants;
import com.daisy.lotterysystem.common.exception.ControllerException;
import com.daisy.lotterysystem.common.pojo.CommonResult;
import com.daisy.lotterysystem.common.utils.JacksonUtil;
import com.daisy.lotterysystem.controller.param.CreatePrizeParam;
import com.daisy.lotterysystem.controller.param.PageParam;
import com.daisy.lotterysystem.controller.result.FindPrizeListResult;
import com.daisy.lotterysystem.service.PictureService;
import com.daisy.lotterysystem.service.PrizeService;
import com.daisy.lotterysystem.service.dto.PageListDTO;
import com.daisy.lotterysystem.service.dto.PrizeDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.stream.Collectors;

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

    /**
     * 获取奖品列表
     */
    @RequestMapping("/prize/find-list")
    public CommonResult<FindPrizeListResult> findPrizeListResult(PageParam param) {
        log.info("getPrizeList param: {}", JacksonUtil.writeValueAsString(param));
        PageListDTO<PrizeDTO> prizeDTO =  prizeService.findPrizeList(param);
        return CommonResult.success(convertToFindPrizeListResult(prizeDTO));

    }

    private FindPrizeListResult convertToFindPrizeListResult(PageListDTO<PrizeDTO> pageListDTO) {
        if(pageListDTO==null){
            throw new ControllerException(ControllerErrorCodeConstants.FIND_PRIZE_LIST_ERROR);
        }
        FindPrizeListResult result = new FindPrizeListResult();
        result.setTotal(pageListDTO.getTotal());
        result.setRecords(pageListDTO.getRecords().stream().map(
                prizeDTO -> {
                    FindPrizeListResult.PrizeInfo prizeInfo = new FindPrizeListResult.PrizeInfo();
                    prizeInfo.setPrizeId(prizeDTO.getPrizeId());
                    prizeInfo.setPrizeName(prizeDTO.getName());
                    prizeInfo.setImageUrl(prizeDTO.getImageUrl());
                    prizeInfo.setPrice(prizeDTO.getPrice());
                    prizeInfo.setDescription(prizeDTO.getDescription());
                    return prizeInfo;
                }
        ).collect(Collectors.toList()));
        return result;
    }
}
