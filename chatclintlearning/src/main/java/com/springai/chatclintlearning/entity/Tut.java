package com.springai.chatclintlearning.entity;

public class Tut {

    private String title;
    private String content;
    private String developedYear;

    public Tut() {
    }

    public Tut(String title, String content, String createdYear) {
        this.title = title;
        this.content = content;
        this.developedYear = createdYear;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDevelopedYear() {
        return developedYear;
    }

    public void setDevelopedYear(String developedYear) {
        this.developedYear = developedYear;
    }
}
