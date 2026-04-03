package com.sandeep.url_shortner.model;

public class UrlDto {
    private String originalUrl;
    private String expirationDate; //optional

    public UrlDto(String originalUrl, String expirationDate) {
        this.originalUrl = originalUrl;
        this.expirationDate = expirationDate;
    }

    public UrlDto() {
    }

    public String getOriginalUrl() {
        return originalUrl;
    }



    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }
    @Override
    public String toString() {
        return "UrlDto{" +
                "originalUrl='" + originalUrl + '\'' +
                ", expirationDate='" + expirationDate + '\'' +
                '}';
    }
}
