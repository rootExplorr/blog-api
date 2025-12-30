package com.example.blogapi.model;

public class ContentBlock {
    private String type; // 'text' or 'image'
    private String data;
    private String caption;
    private String alt;

    public ContentBlock() {}

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getCaption() { return caption; }
    public void setCaption(String caption) { this.caption = caption; }

    public String getAlt() { return alt; }
    public void setAlt(String alt) { this.alt = alt; }
}
