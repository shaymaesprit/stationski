package org.example.stationski.controllers;

import org.example.stationski.Services.Interface.IPisteService;
import org.example.stationski.entities.Piste;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/piste")
public class PisteCR {
    private final IPisteService pisteService;

    public PisteCR(IPisteService pisteService) {
        this.pisteService = pisteService;
    }
    @PostMapping("/add")
    public Piste addPiste(@RequestBody Piste piste) {
        return pisteService.addPiste(piste);
    }

    // ✅ Récupérer toutes les pistes
    @GetMapping("/all")
    public List<Piste> getAllPistes() {
        return pisteService.retriveAll();
    }

    // ✅ Récupérer une piste par ID
    @GetMapping("/{id}")
    public Piste getPiste(@PathVariable Long id) {
        return pisteService.retrievePist(id);
    }

    // ✅ Mettre à jour une piste
    @PutMapping("/update")
    public Piste updatePiste(@RequestBody Piste piste) {
        return pisteService.updatePiste(piste);
    }

    // ✅ Supprimer une piste
    @DeleteMapping("/{id}")
    public void deletePiste(@PathVariable Long id) {
        pisteService.deletePiste(id);
    }
}
