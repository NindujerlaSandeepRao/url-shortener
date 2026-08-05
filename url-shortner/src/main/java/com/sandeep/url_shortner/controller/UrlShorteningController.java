package com.sandeep.url_shortner.controller;


import com.sandeep.url_shortner.model.Url;
import com.sandeep.url_shortner.model.UrlDto;
import com.sandeep.url_shortner.model.UrlErrorResponseDto;
import com.sandeep.url_shortner.model.UrlResponseDto;
import com.sandeep.url_shortner.service.UrlService;
import com.sandeep.url_shortner.service.UrlServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;

@RestController
public class UrlShorteningController {

    @Autowired
    private UrlServiceImpl urlService;

    @PostMapping("/generate")
    public ResponseEntity<?> generateShorLink(@RequestBody UrlDto urlDto){
        Url urlToRet=urlService.generateShortLink(urlDto);
        if(urlToRet !=null){
            UrlResponseDto urlResponseDto=new UrlResponseDto();
            urlResponseDto.setOriginalUrl(urlDto.getOriginalUrl());
            urlResponseDto.setShortLink(urlToRet.getShortUrl());
            urlResponseDto.setExpirationDate(urlToRet.getExpirationTime());
            return new ResponseEntity<UrlResponseDto>(urlResponseDto, HttpStatus.OK);
        }
        UrlErrorResponseDto urlErrorResponseDto=new UrlErrorResponseDto();
        urlErrorResponseDto.setStatus("404");
        urlErrorResponseDto.setError("There was an error processing your request. Please try again");
        return new ResponseEntity<UrlErrorResponseDto>(urlErrorResponseDto,HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{shortLink}")
    public ResponseEntity<?> redirectToOriginalUrl(@PathVariable String shortLink,HttpServletResponse response) throws IOException {
        if(StringUtils.isEmpty(shortLink)){
            UrlErrorResponseDto urlErrorResponseDto=new UrlErrorResponseDto();
            urlErrorResponseDto.setError("Invalid Url");
            urlErrorResponseDto.setStatus("400");
            return new ResponseEntity<UrlErrorResponseDto>(urlErrorResponseDto,HttpStatus.BAD_REQUEST);
        }
        Url urlToRet= urlService.getEncodedUrl(shortLink);
        if(urlToRet==null){
            UrlErrorResponseDto urlErrorResponseDto=new UrlErrorResponseDto();
            urlErrorResponseDto.setError("URL does not exist or it might have expired");
            urlErrorResponseDto.setStatus("400");
            return new ResponseEntity<UrlErrorResponseDto>(urlErrorResponseDto,HttpStatus.BAD_REQUEST);

        }
        if(urlToRet.getExpirationTime().isBefore(LocalDateTime.now())){
            urlService.deleteShortLink(urlToRet);
            UrlErrorResponseDto urlErrorResponseDto=new UrlErrorResponseDto();
            urlErrorResponseDto.setError("URL Expired. Please try generating a new one");
            urlErrorResponseDto.setStatus("400");
            return new ResponseEntity<UrlErrorResponseDto>(urlErrorResponseDto,HttpStatus.BAD_REQUEST);

        }
        response.sendRedirect(urlToRet.getOriginalUrl());
        return ResponseEntity.status(HttpStatus.FOUND).build();
    }
}
