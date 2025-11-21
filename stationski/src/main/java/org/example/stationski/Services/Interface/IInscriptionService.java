package org.example.stationski.Services.Interface;

import org.example.stationski.entities.Inscription;

import java.util.List;

public interface IInscriptionService {


    Inscription addRegistrationAndAssignToSkier(Inscription inscription, Long numSkier);
    Inscription assignRegistrationToCourse(Long numRegistration, Long numCourse);
    Inscription addRegistrationAndAssignToSkierAndCourse(Inscription inscription, Long numSkieur, Long numCours);

}
