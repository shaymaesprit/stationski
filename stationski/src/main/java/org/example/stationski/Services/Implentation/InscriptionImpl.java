package org.example.stationski.Services.Implentation;

import org.example.stationski.Services.Interface.IInscriptionService;
import org.example.stationski.entities.Cours;
import org.example.stationski.entities.Inscription;
import org.example.stationski.entities.Skieur;
import org.example.stationski.entities.TypeCours;
import org.example.stationski.repositories.CoursRepos;
import org.example.stationski.repositories.InscriptionRepo;
import org.example.stationski.repositories.SkieurRepo;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;


public class InscriptionImpl implements IInscriptionService {
    private final InscriptionRepo inscriptionRepository;
    private final SkieurRepo skieurRepository;
    private final CoursRepos coursRepository;

    public InscriptionImpl(InscriptionRepo inscriptionRepository, SkieurRepo skieurRepository, CoursRepos coursRepository) {
        this.inscriptionRepository = inscriptionRepository;
        this.skieurRepository = skieurRepository;
        this.coursRepository = coursRepository;
    }
    @Override
        public Inscription addRegistrationAndAssignToSkier(Inscription inscription, Long numSkier) {

            Skieur skieur = skieurRepository.findById(numSkier).orElseThrow();

            inscription.setSkieur(skieur);

            if (skieur.getInscription() == null) {
                skieur.setInscription(new ArrayList<>());
            }
            skieur.getInscription().add(inscription);

            return inscriptionRepository.save(inscription);
        }

        public Inscription assignRegistrationToCourse(Long numRegistration, Long numCourse) {
            Inscription inscription = inscriptionRepository.findById(numRegistration).orElseThrow();
            Cours cours = coursRepository.findById(numCourse).orElseThrow();
            inscription.setCours(cours);

            if (cours.getInscription() == null) {
                cours.setInscription(new ArrayList<>());
            }
            if (!cours.getInscription().contains(inscription)) {
                cours.getInscription().add(inscription);
            }

            return inscriptionRepository.save(inscription);
        }
        public Inscription addRegistrationAndAssignToSkierAndCourse(
                Inscription inscription,
                Long numSkieur,
                Long numCours){

            Skieur skieur = skieurRepository.findById(numSkieur).orElseThrow();

            Cours cours = coursRepository.findById(numCours).orElseThrow();

            if (cours.getTypeCours() == TypeCours.COLLECTIF_ENFANT ||
                    cours.getTypeCours() == TypeCours.COLLECTIF_ADULTE) {

                if (cours.getInscription() != null && cours.getInscription().size() >= 6) {
                    throw new RuntimeException("Cannot register: Course already has 6 skiers.");
                }
            }

            int age = Period.between(skieur.getDateNaissance(), LocalDate.now()).getYears();

            if (cours.getTypeCours() == TypeCours.COLLECTIF_ENFANT && age > 12) {
                throw new RuntimeException("Skieur too old for COLLECTIF_ENFANT course.");
            }

            if (cours.getTypeCours() == TypeCours.COLLECTIF_ADULTE && age <= 12) {
                throw new RuntimeException("Skieur too young for COLLECTIF_ADULTE course.");
            }

            inscription.setSkieur(skieur);
            inscription.setCours(cours);

            if (skieur.getInscription() == null)
                skieur.setInscription(new ArrayList<>());
            skieur.getInscription().add(inscription);

            if (cours.getInscription() == null)
                cours.setInscription(new ArrayList<>());
            cours.getInscription().add(inscription);

            return inscriptionRepository.save(inscription);
        }
    }
