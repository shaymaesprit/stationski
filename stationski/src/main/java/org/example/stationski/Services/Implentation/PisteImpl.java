package org.example.stationski.Services.Implentation;

import org.example.stationski.Services.Interface.IPisteService;
import org.example.stationski.entities.Piste;
import org.example.stationski.repositories.PisteRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PisteImpl implements IPisteService {
    private final PisteRepo pisteRepo;

    public PisteImpl(PisteRepo pisteRepo) {
        this.pisteRepo = pisteRepo;
    }

    @Override
    public List<Piste> retriveAll() {
        return pisteRepo.findAll();
    }

    @Override
    public Piste addPiste(Piste piste) {
        return pisteRepo.save(piste);
    }

    @Override
    public Piste updatePiste(Piste piste) {
        return pisteRepo.save(piste);
    }

    @Override
    public Piste retrievePist(Long numPiste) {
        return pisteRepo.findById(numPiste).orElseThrow();
    }

    @Override
    public void deletePiste(Long numPiste) {
        pisteRepo.deleteById(numPiste);
    }
}
