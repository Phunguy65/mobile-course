package com.example.demoadvancedgridview;

import java.io.Serializable;

public class ImageItem implements Serializable {
    private int img;

    public ImageItem(int img,String name) {
        this.name = name;
        this.img = img;
    }

    private String name;

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
