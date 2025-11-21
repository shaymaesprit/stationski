package org.example.stationski.Services.Implentation;

import jakarta.servlet.Registration;
import org.example.stationski.Services.Interface.IskieurService;
import org.example.stationski.entities.Piste;
import org.example.stationski.entities.Skieur;
import org.example.stationski.entities.TypeAbonnement;
import org.example.stationski.repositories.PisteRepo;
import org.example.stationski.repositories.SkieurRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkieurImpl implements IskieurService {
    private final SkieurRepo skieurRepo;
    private final PisteRepo pisteRepo;

    public SkieurImpl(SkieurRepo skieurRepo, PisteRepo pisteRepo) {
        this.skieurRepo = skieurRepo;
        this.pisteRepo = pisteRepo;
    }

    @Override
    public List<Skieur> findByName(String name) {
        return skieurRepo.findAll();
    }

    @Override
    public Skieur addSkieur(Skieur skieur) {
        return skieurRepo.save(skieur);
    }

    @Override
    public void removeSkieur(Long numSkieur) {
        skieurRepo.deleteById(numSkieur);

    }

    @Override
    public Skieur retrieveSkieur(Long numSkieur) {
        return skieurRepo.findById(numSkieur).orElseThrow();
    }

    @Override
    public Skieur assignSkierToPiste(Long numSkieur, Long numPiste) {
        Skieur skieur = skieurRepo.findById(numSkieur).orElseThrow();

        Piste piste = pisteRepo.findById(numPiste).orElseThrow();

        if (skieur.getPistes() == null) skieur.setPistes(new ArrayList<>());
        if (piste.getSkieurs() == null) piste.setSkieurs(new ArrayList<>());

        if (!skieur.getPistes().contains(piste)) skieur.getPistes().add(piste);
        if (!piste.getSkieurs().contains(skieur)) piste.getSkieurs().add(skieur);

        return skieurRepo.save(skieur);
    }

    @Override
    public Skieur addSkierAndAssignToCourse(Skieur skier, Long numCourse) {
        return null;
    }

    @Override
    public List<Skieur> retrieveSkiersBySubscriptionType(TypeAbonnement typeAbonnement) {
        return List.of();
    }

}
