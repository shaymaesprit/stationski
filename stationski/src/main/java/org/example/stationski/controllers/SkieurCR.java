package org.example.stationski.controllers;

import org.example.stationski.Services.Interface.IskieurService;
import org.example.stationski.entities.Moniteur;
import org.example.stationski.entities.Skieur;
import org.example.stationski.entities.TypeAbonnement;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/skieur")
public class SkieurCR {
    private final IskieurService iskieurService;

    public SkieurCR(IskieurService iskieurService) {
        this.iskieurService = iskieurService;
    }
    @PostMapping("/add")
    public Skieur addSkieur(@RequestBody Skieur skieur) {
        return iskieurService.addSkieur(skieur);
    }

    @GetMapping("/all")
    public List<Skieur> getAllSkieurs() {
        return iskieurService.findByName(""); // ou skieurService.retrieveAll();
    }

    @GetMapping("/{id}")
    public Skieur getSkieur(@PathVariable Long id) {
        return iskieurService.retrieveSkieur(id);
    }

    @DeleteMapping("/{id}")
    public void deleteSkieur(@PathVariable Long id) {
        iskieurService.removeSkieur(id);
    }
    @PostMapping("/assign-piste/{numSkieur}/{numPiste}")
    public Skieur assignSkierToPiste(@PathVariable Long numSkieur,
                                     @PathVariable Long numPiste) {
        return IskieurService.assignSkierToPiste(numSkieur, numPiste);
    }

    @PostMapping("/add-course/{numCourse}")
    public Skieur addSkierAndAssignToCourse(@RequestBody Skieur skier,
                                            @PathVariable Long numCourse) {
        return IskieurService.addSkierAndAssignToCourse(skier, numCourse);
    }

    @GetMapping("/by-subscription")
    public List<Skieur> getSkiersBySubscriptionType(@RequestParam TypeAbonnement type) {
        return IskieurService.retrieveSkiersBySubscriptionType(type);
    }

}

