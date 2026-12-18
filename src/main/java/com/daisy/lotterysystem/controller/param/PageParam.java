package com.daisy.lotterysystem.controller.param;

import lombok.Data;

import java.io.Serializable;

@Data
public class PageParam implements Serializable {
    /**
     * 当前页，默认为一
     */
    private Integer currentPage = 1;
    /**
     * 当前页数量
     */
    private Integer pageSize = 10;

    public Integer offSet(){
        return (currentPage-1)*pageSize;
    }

}
