package com.theeverafter.controller;

import com.theeverafter.model.SongRequest;
import com.theeverafter.service.SongRequestService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/song-requests")
public class SongRequestController {

    private final SongRequestService songRequestService;

    public SongRequestController(SongRequestService songRequestService) {
        this.songRequestService = songRequestService;
    }

    @PostMapping
    public SongRequest createSongRequest(@RequestBody SongRequest songRequest) {
        return songRequestService.createSongRequest(songRequest);
    }

    @GetMapping("/{id}")
    public SongRequest getSongRequestById(@PathVariable Long id) {
        return songRequestService.getSongRequestById(id);
    }

    @GetMapping
    public List<SongRequest> getAllSongRequests() {
        return songRequestService.getAllSongRequests();
    }

    @PutMapping("/{id}")
    public SongRequest updateSongRequest(@PathVariable Long id, @RequestBody SongRequest songRequest) {
        return songRequestService.updateSongRequest(id, songRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteSongRequest(@PathVariable Long id) {
        songRequestService.deleteSongRequest(id);
    }
}
