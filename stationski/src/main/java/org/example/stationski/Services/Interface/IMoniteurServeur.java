package org.example.stationski.Services.Interface;

import org.example.stationski.entities.Moniteur;
import org.example.stationski.entities.Support;

import java.util.List;

public interface IMoniteurServeur {
    public List<Moniteur> retrieveAllMoniteurs();
    public Moniteur addMoniteur(Moniteur  moniteur);
    public Moniteur updateMoniteur (Moniteur moniteur);
    public Moniteur retrieveMoniteur (Long numMoniteur);
    public void deleteMoniteur(Long numMoniteur);
    public Moniteur addInstructorAndAssignToCourse(Moniteur moniteur, Long numCourse);
    public List<Integer> numWeeksCourseOfInstructorBySupport(Long numInstructor, Support support);
}
