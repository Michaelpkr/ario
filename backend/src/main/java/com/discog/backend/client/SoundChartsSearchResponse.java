package com.discog.backend.client;

import lombok.Data;

import java.util.List;

@Data
public class SoundChartsSearchResponse {
    List<SoundChartsArtist> items;
}
