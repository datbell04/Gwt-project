package com.hello.shared.model;

import java.io.Serializable;

public class Subject implements Serializable {
    private int id;
    private String name;
    private String token;
//    private String title;

    public Subject() {}
    public Subject(int id, String name, String token) {
        this.id = id;
        this.name = name;
        this.token = token;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getToken() {
        return token;
    }
//    public String getTitle() {
//    	return title;
//    }
}