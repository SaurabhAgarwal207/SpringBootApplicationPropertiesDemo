package com.saurabh.sb.appproperties.demo.model;

import java.util.List;
import java.util.Map;

public class App {
    List<String> info;
    Map<String,String> category;

    public List<String> getInfo() {
        return info;
    }

    public void setInfo(List<String> info) {
        this.info = info;
    }

    public Map<String, String> getCategory() {
        return category;
    }

    public void setCategory(Map<String, String> category) {
        this.category = category;
    }
}
