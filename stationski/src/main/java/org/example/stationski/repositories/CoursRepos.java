package org.example.stationski.repositories;

import org.example.stationski.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoursRepos extends JpaRepository<Cours,Long> {
}
