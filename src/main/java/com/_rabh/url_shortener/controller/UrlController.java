package com._rabh.url_shortener.controller;

import com._rabh.url_shortener.dto.CreateUrlRequest;
import com._rabh.url_shortener.dto.CreateUrlResponse;
import com._rabh.url_shortener.dto.UrlResponse;
import com._rabh.url_shortener.entity.Url;
import com._rabh.url_shortener.service.QrService;
import com._rabh.url_shortener.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("api/url")
@RequiredArgsConstructor
public class UrlController {
    @Value("${app.base-url}")
    private String baseUrl;

    private final UrlService urlService;
    private final QrService qrService;

    @PostMapping
    public ResponseEntity<CreateUrlResponse> create(@Valid @RequestBody CreateUrlRequest request){
        Url url=urlService.create(request.longUrl(),request.customAlias(),request.expiresAt());
        CreateUrlResponse response=new CreateUrlResponse(baseUrl+ "/" + url.getShortCode(), url.getShortCode(), url.getLongUrl(), url.getExpiresAt());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<UrlResponse> list() {
        List<Url> urls = urlService.listForCurrentUser();
        Map<Long, Long> counts = urlService.clickCountsList(urls);
        return urls.stream().map(x -> new UrlResponse(x.getId(), baseUrl + "/" + x.getShortCode(), x.getShortCode(), x.getLongUrl(), x.getExpiresAt(), x.getCreatedAt(), counts.getOrDefault(x.getId(), 0L))).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        urlService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/qr")
    public ResponseEntity<byte[]> qr(@PathVariable Long id) {
        Url url = urlService.getOwnedUrl(id);
        byte[] png = qrService.generate(baseUrl + "/" + url.getShortCode());
        return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(png);
    }

}
