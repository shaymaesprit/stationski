package org.example.stationski.repositories;

import org.example.stationski.entities.Moniteur;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MoniteurRepo extends CrudRepository<Moniteur,Long> {
}
