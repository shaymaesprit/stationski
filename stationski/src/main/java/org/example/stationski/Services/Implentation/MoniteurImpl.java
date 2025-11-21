package org.example.stationski.Services.Implentation;

import org.example.stationski.Services.Interface.IMoniteurServeur;
import org.example.stationski.entities.Cours;
import org.example.stationski.entities.Inscription;
import org.example.stationski.entities.Moniteur;
import org.example.stationski.entities.Support;
import org.example.stationski.repositories.CoursRepos;
import org.example.stationski.repositories.MoniteurRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class MoniteurImpl implements IMoniteurServeur {
    public final MoniteurRepo moniteurRepo;
    public final CoursRepos  coursRepos;

    public MoniteurImpl(MoniteurRepo moniteurRepo, CoursRepos coursRepos) {
        this.moniteurRepo = moniteurRepo;
        this.coursRepos = coursRepos;
    }

    @Override
    public List<Moniteur> retrieveAllMoniteurs() {
        return List.of();
    }

    @Override
    public Moniteur addMoniteur(Moniteur moniteur) {
        return moniteurRepo.save(moniteur);
    }

    @Override
    public Moniteur updateMoniteur(Moniteur moniteur) {
        return moniteurRepo.save(moniteur);
    }

    @Override
    public Moniteur retrieveMoniteur(Long numMoniteur) {
        return moniteurRepo.findById(numMoniteur).orElseThrow();
    }

    @Override
    public void deleteMoniteur(Long numMoniteur) {
        moniteurRepo.deleteById(numMoniteur);

    }

    @Override
    public Moniteur addInstructorAndAssignToCourse(Moniteur moniteur, Long numCourse) {
        Cours cours = coursRepos.findById(numCourse).orElseThrow();

        if (moniteur.getCours() == null) {
            moniteur.setCours(new ArrayList<>());
        }

        moniteur.getCours().add(cours);

        return moniteurRepo.save(moniteur);
    }

    @Override
    public List<Integer> numWeeksCourseOfInstructorBySupport(Long numInstructor, Support support) {
        Moniteur moniteur = moniteurRepo.findById(numInstructor).orElseThrow();
        List<Integer> weeks = new ArrayList<>();

        if (moniteur.getCours() != null) {
            for (Cours cours : moniteur.getCours()) {
                if (cours.getSupport() == support && cours.getInscription() != null) {
                    for (Inscription insc : cours.getInscription()) {
                        weeks.add(insc.getNumSemaine());
                    }
                }
            }
        }

        return weeks.stream().distinct().sorted().toList();
    }
}
