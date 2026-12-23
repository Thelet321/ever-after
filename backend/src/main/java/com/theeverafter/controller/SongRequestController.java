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

// REST endpoints for SongRequest, under /api/song-requests.
@RestController
@RequestMapping("/api/song-requests")
public class SongRequestController {

    private final SongRequestService songRequestService;

    public SongRequestController(SongRequestService songRequestService) {
        this.songRequestService = songRequestService;
    }

    // POST /api/song-requests - creates a new song request.
    @PostMapping
    public SongRequest createSongRequest(@RequestBody SongRequest songRequest) {
        return songRequestService.createSongRequest(songRequest);
    }

    // GET /api/song-requests/{id} - returns one song request.
    @GetMapping("/{id}")
    public SongRequest getSongRequestById(@PathVariable Long id) {
        return songRequestService.getSongRequestById(id);
    }

    // GET /api/song-requests - returns every song request.
    @GetMapping
    public List<SongRequest> getAllSongRequests() {
        return songRequestService.getAllSongRequests();
    }

    // PUT /api/song-requests/{id} - updates a song request.
    @PutMapping("/{id}")
    public SongRequest updateSongRequest(@PathVariable Long id, @RequestBody SongRequest songRequest) {
        return songRequestService.updateSongRequest(id, songRequest);
    }

    // DELETE /api/song-requests/{id} - deletes a song request.
    @DeleteMapping("/{id}")
    public void deleteSongRequest(@PathVariable Long id) {
        songRequestService.deleteSongRequest(id);
    }
}
