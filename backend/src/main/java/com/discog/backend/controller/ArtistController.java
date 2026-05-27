package com.discog.backend.controller;

import com.discog.backend.client.SoundChartsArtist;
import com.discog.backend.service.SoundChartsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/artists")
@RequiredArgsConstructor
public class ArtistController {
    private final SoundChartsService soundChartsService;

    @CrossOrigin(origins = {"http://localhost:5173", "https://ario-three.vercel.app"})
    @GetMapping("/artist")
    public SoundChartsArtist singleArtist(@RequestParam String query) {
        return soundChartsService.getIndividualArtist(query);
    }
}