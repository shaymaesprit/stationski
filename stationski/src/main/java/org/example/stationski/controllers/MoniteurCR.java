package org.example.stationski.controllers;

import org.example.stationski.Services.Interface.IMoniteurServeur;
import org.example.stationski.entities.Moniteur;
import org.example.stationski.entities.Piste;
import org.example.stationski.entities.Skieur;
import org.example.stationski.entities.Support;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/moniteur")
public class MoniteurCR {
    private final IMoniteurServeur moniteurServeur;

    public MoniteurCR(IMoniteurServeur moniteurServeur) {
        this.moniteurServeur = moniteurServeur;
    }
    @PostMapping("/add")
    public Moniteur addMoniteur(@RequestBody Moniteur moniteur) {
        return moniteurServeur.addMoniteur(moniteur);
    }
    @GetMapping("/{id}")
    public Moniteur getMoniteur(@PathVariable Long id) {
        return moniteurServeur.retrieveMoniteur(id);
    }
    @PutMapping("/update")
    public Moniteur updateMoniteur(@RequestBody Moniteur moniteur) {
        return moniteurServeur.updateMoniteur(moniteur);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteMoniteur(@PathVariable Long id) {
        moniteurServeur.deleteMoniteur(id);
    }

    @PostMapping("/add-course/{numCourse}")
    public Moniteur addInstructorAndAssignToCourse(@RequestBody Moniteur moniteur,
                                                   @PathVariable Long numCourse) {
        return moniteurServeur.addInstructorAndAssignToCourse(moniteur, numCourse);
    }

    @GetMapping("/{numInstructor}/weeks")
    public List<Integer> getWeeksOfInstructorBySupport(@PathVariable Long numInstructor,
                                                       @RequestParam Support support) {
        return moniteurServeur.numWeeksCourseOfInstructorBySupport(numInstructor, support);
    }

}
