package com.example.recycleview.Models;

public class FoodModels {
    int images1;
    String text;

    public int getImage1() {
        return images1;
    }

    public void setImage1(int image1) {
        this.images1 = image1;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public FoodModels(int images1, String text) {
        this.images1 = images1;
        this.text = text;
    }

    public int getImages1() {
        return images1;
    }
}
