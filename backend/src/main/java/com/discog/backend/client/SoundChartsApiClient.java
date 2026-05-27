package com.discog.backend.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "soundChartsApi", url = "https://customer.api.soundcharts.com")
public interface SoundChartsApiClient {

    @GetMapping(value = "/api/v2/artist/search/{term}")
    public   SoundChartsSearchResponse search(
            @RequestHeader("x-app-id") String appId,
            @RequestHeader("x-api-key") String apiKey,
            @PathVariable("term") String term
    );


}