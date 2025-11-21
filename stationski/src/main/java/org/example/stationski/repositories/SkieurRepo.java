package org.example.stationski.repositories;

import org.example.stationski.entities.Skieur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SkieurRepo extends JpaRepository<Skieur,Long> {
}
