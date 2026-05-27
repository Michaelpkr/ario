package com.discog.backend.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SoundChartsArtist {

    @JsonProperty("uuid")
    String uuid;
    @JsonProperty("name")
    String name;
    @JsonProperty("slug")
    String slug;
    @JsonProperty("imageUrl")
    String imageUrl;
    @JsonProperty("appUrl")
    String appUrl;
    @JsonProperty("countryCode")
    String countryCode;
    @JsonProperty("careerStage")
    String careerStage;
}