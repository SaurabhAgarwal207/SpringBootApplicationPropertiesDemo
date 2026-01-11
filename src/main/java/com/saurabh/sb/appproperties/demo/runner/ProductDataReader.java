package com.saurabh.sb.appproperties.demo.runner;

import com.saurabh.sb.appproperties.demo.model.App;
import com.saurabh.sb.appproperties.demo.model.Brand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@ConfigurationProperties("product")
@PropertySource("classpath:product.properties")
public class ProductDataReader implements CommandLineRunner {
    private App app;
    private String type;
    private Brand brand;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(this);
    }

    public App getApp() {
        return app;
    }

    public void setApp(App app) {
        this.app = app;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "ProductDataReader{" +
                "app=> Info : " + app.getInfo() +" Category :"+app.getCategory()+
                ", type='" + type + '\'' +
                ", brand=" + brand +
                '}';
    }
}
