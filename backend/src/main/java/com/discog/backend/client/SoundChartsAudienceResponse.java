package com.discog.backend.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

// TODO: Step 2 — Fill out this class to match the audience API response.
// The API returns a JSON object with an "items" array. Each item has:
//   - "date" (String)
//   - "followerCount" (Long)
// Add those two fields to the AudienceItem inner class below,
// then make sure SoundChartsAudienceResponse maps the "items" array correctly.
// Look at how SoundChartsSearchResponse and SoundChartsArtist are structured — same pattern.

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SoundChartsAudienceResponse {

    @JsonProperty("items")
    private List<AudienceItem> items;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AudienceItem {
        // Add your fields here
    }
}