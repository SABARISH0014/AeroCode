package com.aerocode.model;

import java.io.Serializable;
import java.util.Date;

public class Snippet implements Serializable {
    private static final long serialVersionUID = 1L;

    private String title;
    private String language;
    private String codeContent;
    private String tags;
    private Date createdAt;

    public Snippet(String title, String language, String codeContent, String tags) {
        this.title = title;
        this.language = language;
        this.codeContent = codeContent;
        this.tags = tags;
        this.createdAt = new Date();
    }

    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public String getCodeContent() { return codeContent; }
    public String getTags() { return tags; }
    public Date getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "[" + language + "] " + title;
    }
}