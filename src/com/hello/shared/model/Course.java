package com.hello.shared.model;

import java.io.Serializable;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private int maMh;
    private String title;
    private int price;
    private String imageUrl;
    private String makh;
    private String courseToken; 
    private String subjectToken;

    public Course() {}

    public Course(int maMh, String title, int price, String imageUrl, String makh,String courseToken, String subjectToken) {
        this.maMh = maMh;
        this.title = title;
        this.price = price;
        this.imageUrl = imageUrl;
        this.makh = makh;
        this.courseToken = courseToken;
        this.subjectToken = subjectToken;
    }

    public int getMaMh() { return maMh; }
    public String getTitle() { return title; }
    public int getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }
    public String getMaKh() { return makh; }
    public String getSubjectToken() { return subjectToken; }

    // Token duy nhất cho khoá học là makh
    public String getToken() {
        return courseToken;
    }
}