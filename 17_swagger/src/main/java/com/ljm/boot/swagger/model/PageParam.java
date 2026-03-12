package com.ljm.boot.swagger.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.HashMap;

@Schema(description = "分页查询条件封装类")
public class PageParam {

    @Schema(description = "当前页")
    private Integer currentPage;

    @Schema(description = "每页展示多少条数据")
    private Integer pageSize;

    @Schema(description = "查询条件")
    private HashMap<String,String> condition;


    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public HashMap<String, String> getCondition() {
        return condition;
    }

    public void setCondition(HashMap<String, String> condition) {
        this.condition = condition;
    }
}
