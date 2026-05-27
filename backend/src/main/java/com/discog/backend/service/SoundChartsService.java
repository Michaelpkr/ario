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

        return response.getItems().stream().findFirst().orElse(null);
    }
}