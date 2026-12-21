package com.theeverafter.controller;

import com.theeverafter.model.DesignIdea;
import com.theeverafter.service.DesignIdeaService;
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
@RequestMapping("/api/design-ideas")
public class DesignIdeaController {

    private final DesignIdeaService designIdeaService;

    public DesignIdeaController(DesignIdeaService designIdeaService) {
        this.designIdeaService = designIdeaService;
    }

    @PostMapping
    public DesignIdea createDesignIdea(@RequestBody DesignIdea designIdea) {
        return designIdeaService.createDesignIdea(designIdea);
    }

    @GetMapping("/{id}")
    public DesignIdea getDesignIdeaById(@PathVariable Long id) {
        return designIdeaService.getDesignIdeaById(id);
    }

    @GetMapping
    public List<DesignIdea> getAllDesignIdeas() {
        return designIdeaService.getAllDesignIdeas();
    }

    @PutMapping("/{id}")
    public DesignIdea updateDesignIdea(@PathVariable Long id, @RequestBody DesignIdea designIdea) {
        return designIdeaService.updateDesignIdea(id, designIdea);
    }

    @DeleteMapping("/{id}")
    public void deleteDesignIdea(@PathVariable Long id) {
        designIdeaService.deleteDesignIdea(id);
    }
}
