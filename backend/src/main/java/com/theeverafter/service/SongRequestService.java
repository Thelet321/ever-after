package com.theeverafter.service;

import com.theeverafter.model.SongRequest;
import com.theeverafter.repository.SongRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongRequestService {

    private final SongRequestRepository songRequestRepository;

    public SongRequestService(SongRequestRepository songRequestRepository) {
        this.songRequestRepository = songRequestRepository;
    }

    public SongRequest createSongRequest(SongRequest songRequest) {
        return songRequestRepository.save(songRequest);
    }

    public SongRequest getSongRequestById(Long id) {
        return songRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SongRequest not found with id: " + id));
    }

    public List<SongRequest> getAllSongRequests() {
        return songRequestRepository.findAll();
    }

    public SongRequest updateSongRequest(Long id, SongRequest updatedSongRequest) {
        SongRequest existingSongRequest = getSongRequestById(id);
        if (updatedSongRequest.getEvent() != null) {
            existingSongRequest.setEvent(updatedSongRequest.getEvent());
        }
        if (updatedSongRequest.getGuest() != null) {
            existingSongRequest.setGuest(updatedSongRequest.getGuest());
        }
        if (updatedSongRequest.getTitle() != null) {
            existingSongRequest.setTitle(updatedSongRequest.getTitle());
        }
        if (updatedSongRequest.getArtist() != null) {
            existingSongRequest.setArtist(updatedSongRequest.getArtist());
        }
        if (updatedSongRequest.getStatus() != null) {
            existingSongRequest.setStatus(updatedSongRequest.getStatus());
        }
        return songRequestRepository.save(existingSongRequest);
    }

    public void deleteSongRequest(Long id) {
        songRequestRepository.deleteById(id);
    }
}
