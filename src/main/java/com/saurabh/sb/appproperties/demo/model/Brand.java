package com.saurabh.sb.appproperties.demo.model;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;


public class Brand {
    private String name;
    private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Brand{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
