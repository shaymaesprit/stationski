package org.example.stationski.repositories;

import org.example.stationski.entities.Abonnement;
import org.example.stationski.entities.TypeAbonnement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface AbonnementRepo  extends JpaRepository<Abonnement, Long> {
    Set<Abonnement> findByTypeAboOrderByDateDebut(TypeAbonnement typeAbonnement);
    List<Abonnement> findByDateDebutBetween(LocalDate startDate, LocalDate endDate);

}
