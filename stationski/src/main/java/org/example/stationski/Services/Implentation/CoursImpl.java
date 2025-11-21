package org.example.stationski.Services.Implentation;

import org.example.stationski.Services.Interface.ICoursService;
import org.example.stationski.entities.Cours;
import org.example.stationski.repositories.CoursRepos;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursImpl implements ICoursService{
    private final CoursRepos coursRepo;

    public CoursImpl(CoursRepos coursRepo) {
        this.coursRepo = coursRepo;
    }

    @Override
    public List<Cours> findAllCours() {
        return coursRepo.findAll();
    }

    @Override
    public Cours addCours(Cours cours) {
        return coursRepo.save(cours);
    }

    @Override
    public Cours updateCours(Cours cours) {
        return coursRepo.save(cours);
    }

    @Override
    public void deleteCours(Long numCours) {
        coursRepo.deleteById(numCours);

    }

    @Override
    public Cours retrieveCours(Long numCours) {
        return  coursRepo.findById(numCours).orElseThrow();
    }
}
