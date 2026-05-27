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

    // TODO: Step 3 — Add a followerCount field here.
    // This field won't come from SoundCharts directly (it lives in SoundChartsAudienceResponse),
    // so you'll set it manually in the service after fetching the audience data.
    // It does NOT need a @JsonProperty annotation since it isn't deserialized from JSON.
    // Just declare it as: Long followerCount;

}