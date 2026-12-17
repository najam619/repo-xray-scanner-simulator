package com.example.xrayscanner;

public class BodyInfoDetailsModel {
    String title;
    int image;
    String cat;
    String sub_cat;

    public BodyInfoDetailsModel(String title, int image, String cat, String sub_cat) {
        this.title = title;
        this.image = image;
        this.cat = cat;
        this.sub_cat = sub_cat;

    }

    public String getSub_cat() {
        return sub_cat;
    }

    public void setSub_cat(String sub_cat) {
        this.sub_cat = sub_cat;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getCat() {
        return cat;
    }

    public void setCat(String cat) {
        this.cat = cat;
    }
}
