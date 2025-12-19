package com.gsww.iot.model;

public class OpenResponse<T> {
    private String result;
    private OpenResponseData<T> data;

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public OpenResponseData<T> getData() {
        return data;
    }

    public void setData(OpenResponseData<T> data) {
        this.data = data;
    }
}
