package com.theeverafter.service;

import com.theeverafter.model.DesignIdea;
import com.theeverafter.repository.DesignIdeaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Plain CRUD for DesignIdea - no extra rules here.
@Service
public class DesignIdeaService {

    private final DesignIdeaRepository designIdeaRepository;

    public DesignIdeaService(DesignIdeaRepository designIdeaRepository) {
        this.designIdeaRepository = designIdeaRepository;
    }

    // Saves a new design idea to the database.
    public DesignIdea createDesignIdea(DesignIdea designIdea) {
        return designIdeaRepository.save(designIdea);
    }

    // Finds one design idea by id, or throws if it doesn't exist.
    public DesignIdea getDesignIdeaById(Long id) {
        Optional<DesignIdea> result = designIdeaRepository.findById(id);
        if (result.isEmpty()) {
            throw new RuntimeException("DesignIdea not found with id: " + id);
        }
        return result.get();
    }

    // Returns every design idea in the database.
    public List<DesignIdea> getAllDesignIdeas() {
        return designIdeaRepository.findAll();
    }

    // Updates only the fields that were actually provided, leaving the rest of the idea untouched.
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

    // Deletes a design idea by id.
    public void deleteDesignIdea(Long id) {
        designIdeaRepository.deleteById(id);
    }
}
