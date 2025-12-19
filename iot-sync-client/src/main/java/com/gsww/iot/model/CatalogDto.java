package com.gsww.iot.model;

import java.util.List;

public class CatalogDto {

    private String result;

    private Long total;

    private List<Catalog> data;

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public List<Catalog> getData() {
        return data;
    }

    public void setData(List<Catalog> data) {
        this.data = data;
    }
}
