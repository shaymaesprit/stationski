package org.example.stationski.Services.Interface;


import jakarta.servlet.Registration;
import org.example.stationski.entities.Skieur;
import org.example.stationski.entities.TypeAbonnement;

import java.util.List;

public interface IskieurService {
    public List<Skieur> findByName(String name);
    public Skieur addSkieur(Skieur  skieur);
    public void removeSkieur(Long numSkieur);
    public Skieur retrieveSkieur (Long numSkieur);
    public static Skieur assignSkierToPiste(Long numSkieur, Long numPiste);
    public static Skieur addSkierAndAssignToCourse(Skieur skier, Long numCourse);
    public static List<Skieur> retrieveSkiersBySubscriptionType(TypeAbonnement typeAbonnement);
}
