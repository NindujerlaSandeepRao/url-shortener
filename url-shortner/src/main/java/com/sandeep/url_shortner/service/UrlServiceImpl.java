package com.sandeep.url_shortner.service;

import com.google.common.hash.Hashing;
import com.sandeep.url_shortner.model.Url;
import com.sandeep.url_shortner.model.UrlDto;
import com.sandeep.url_shortner.repository.UrlRepository;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

@Component
public class UrlServiceImpl implements UrlService{
    @Autowired
    private UrlRepository urlRepository;

    @Override
    public Url generateShortLink(UrlDto urlDto) {
        if(StringUtils.isNotEmpty(urlDto.getOriginalUrl())){
            String encodedUrl=encodeUrl(urlDto.getOriginalUrl());
            Url urlToPersist=new Url();
            urlToPersist.setShortUrl(encodedUrl);
            urlToPersist.setOriginalUrl(urlDto.getOriginalUrl());
            urlToPersist.setCreationTime(LocalDateTime.now());
            urlToPersist.setExpirationTime(getExpirationDate(urlDto.getExpirationDate(),urlToPersist.getCreationTime()));
            Url urlToRet=persistShortLink(urlToPersist);
            if (urlToRet!=null)
                return urlToRet;
            return null;
        }
        return null;
    }

    private LocalDateTime getExpirationDate(String expirationDate, LocalDateTime creationTime) {
        if(StringUtils.isBlank(expirationDate)){
            return creationTime.plusSeconds(60);
        }
        LocalDateTime expiratrionDatetoRet=LocalDateTime.parse(expirationDate);
        return expiratrionDatetoRet;
    }

    private String encodeUrl(String originalUrl) {
        String encodedurl="";
        LocalDateTime time=LocalDateTime.now();
        // encodedurl= Hashing.murmur3_32_fixed()
        //             .hashString(originalUrl.concat(time.toString()), StandardCharsets.UTF_8)
        //         .toString();

        encodedurl=Hashing.murmur3_128()
                .hashString(orginalUrl.concat(time.toString()), StandardCharsets.UTF_8)
                .toString();

        return encodedurl;
    }

    @Override
    public Url persistShortLink(Url url) {
        Url urlToRet=urlRepository.save(url);
        return urlToRet;
    }

    @Override
    public Url getEncodedUrl(String url) {
        Url urlToRect=urlRepository.findByShortUrl(url);
        return urlToRect;
    }

    @Override
    public void deleteShortLink(Url url) {
        urlRepository.delete(url);
    }
}
