package com.example.xrayscanner;

public class BodyInfoModel {

    int pic;
    String text;
    String categories;

    public BodyInfoModel(int pic, String text, String categories) {
        this.pic = pic;
        this.text = text;
        this.categories = categories;
    }

    public int getPic() {
        return pic;
    }

    public String getText() {
        return text;
    }

    public String getCategories() {
        return categories;
    }

}
