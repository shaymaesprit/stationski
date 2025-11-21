package org.example.stationski.Services.Interface;


import org.example.stationski.entities.Cours;

import java.util.List;

public interface ICoursService {
    public List<Cours> findAllCours();
    public Cours addCours (Cours cours);
    public Cours updateCours(Cours cours);
    public void deleteCours(Long numCours);
    public Cours retrieveCours(Long numCours);

}
