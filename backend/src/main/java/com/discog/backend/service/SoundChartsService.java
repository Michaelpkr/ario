package com.discog.backend.service;

import com.discog.backend.client.SoundChartsApiClient;
import com.discog.backend.client.SoundChartsArtist;
import com.discog.backend.client.SoundChartsSearchResponse;
import com.discog.backend.config.SoundChartsProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SoundChartsService {
    private final SoundChartsApiClient soundChartsApiClient;
    private final SoundChartsProperties soundChartsProperties;

    public SoundChartsArtist getIndividualArtist(String term)
    {
        SoundChartsSearchResponse response = soundChartsApiClient.search(soundChartsProperties.getClientId(), soundChartsProperties.getClientSecret(), term);

        // TODO: Step 4 — After getting the artist, fetch their follower count.
        // 1. Get the first artist from the search response (same as now).
        // 2. Call soundChartsApiClient.getAudience(...) using the artist's uuid.
        //    Pass the same clientId and clientSecret as headers.
        // 3. The audience response contains a list of daily entries — you want the LAST item's followerCount.
        //    Hint: use .getLast() on the items list, or stream().reduce() to get the last element.
        // 4. Set that value on the artist object: artist.setFollowerCount(...)
        // 5. Return the artist.

        return response.getItems().stream().findFirst().orElse(null);
    }
}