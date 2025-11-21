package org.example.stationski.repositories;

import org.example.stationski.entities.Piste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PisteRepo extends JpaRepository<Piste,Long> {
}
