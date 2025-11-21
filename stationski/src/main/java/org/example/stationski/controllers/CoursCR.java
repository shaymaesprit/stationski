package org.example.stationski.controllers;

import org.example.stationski.Services.Interface.ICoursService;
import org.example.stationski.entities.Cours;
import org.example.stationski.entities.Skieur;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cours")
public class CoursCR {
    private final ICoursService iCoursService ;

    public CoursCR(ICoursService iCoursService) {
        this.iCoursService = iCoursService;
    }


    @PostMapping("/add")
    public Cours addCours(@RequestBody Cours cours) {
        return iCoursService.addCours(cours);
    }

    @GetMapping("/all")
    public List<Cours> getAllCours() {
        return iCoursService.findAllCours();
    }

    @GetMapping("/{id}")
    public Cours getCours(@PathVariable Long id) {
        return iCoursService.retrieveCours(id);
    }

    @DeleteMapping("/{id}")
    public void deleteCours(@PathVariable Long id) {
        iCoursService.deleteCours(id);
    }

}
