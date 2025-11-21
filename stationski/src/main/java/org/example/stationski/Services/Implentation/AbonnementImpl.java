package org.example.stationski.Services.Implentation;

import org.example.stationski.Services.Interface.IAbonnementService;
import org.example.stationski.entities.Abonnement;
import org.example.stationski.entities.TypeAbonnement;
import org.example.stationski.repositories.AbonnementRepo;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class AbonnementImpl implements IAbonnementService {
    private AbonnementRepo abonnementRepository;

    public Set<Abonnement> getSubscriptionByType(TypeAbonnement type) {
        return abonnementRepository.findByTypeAboOrderByDateDebut(type);
    }
    public List<Abonnement> retrieveSubscriptionsByDates(LocalDate startDate, LocalDate endDate) {
        return abonnementRepository.findByDateDebutBetween(startDate, endDate);
    }
}
