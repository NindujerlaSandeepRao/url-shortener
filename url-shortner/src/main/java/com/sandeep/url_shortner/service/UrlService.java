package com.sandeep.url_shortner.service;

import com.sandeep.url_shortner.model.Url;
import com.sandeep.url_shortner.model.UrlDto;
import org.springframework.stereotype.Service;

@Service
public interface UrlService {

    public Url generateShortLink(UrlDto urlDto);
    public Url persistShortLink(Url url);
    public Url getEncodedUrl(String url);
    public void deleteShortLink(Url url);
}
