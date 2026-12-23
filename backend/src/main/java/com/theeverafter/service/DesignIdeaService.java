package com.theeverafter.service;

import com.theeverafter.model.DesignIdea;
import com.theeverafter.repository.DesignIdeaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DesignIdeaService {

    private final DesignIdeaRepository designIdeaRepository;

    public DesignIdeaService(DesignIdeaRepository designIdeaRepository) {
        this.designIdeaRepository = designIdeaRepository;
    }

    public DesignIdea createDesignIdea(DesignIdea designIdea) {
        return designIdeaRepository.save(designIdea);
    }

    public DesignIdea getDesignIdeaById(Long id) {
        Optional<DesignIdea> result = designIdeaRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("DesignIdea not found with id: " + id);
        }
        return result.get();
    }

    public List<DesignIdea> getAllDesignIdeas() {
        return designIdeaRepository.findAll();
    }

    public DesignIdea updateDesignIdea(Long id, DesignIdea updatedDesignIdea) {
        DesignIdea existingDesignIdea = getDesignIdeaById(id);
        if (updatedDesignIdea.getEvent() != null) {
            existingDesignIdea.setEvent(updatedDesignIdea.getEvent());
        }
        if (updatedDesignIdea.getCategory() != null) {
            existingDesignIdea.setCategory(updatedDesignIdea.getCategory());
        }
        if (updatedDesignIdea.getTitle() != null) {
            existingDesignIdea.setTitle(updatedDesignIdea.getTitle());
        }
        if (updatedDesignIdea.getNotes() != null) {
            existingDesignIdea.setNotes(updatedDesignIdea.getNotes());
        }
        return designIdeaRepository.save(existingDesignIdea);
    }

    public void deleteDesignIdea(Long id) {
        designIdeaRepository.deleteById(id);
    }
}
