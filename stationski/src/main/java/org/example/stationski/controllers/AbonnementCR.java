package org.example.stationski.controllers;

import org.example.stationski.Services.Interface.IAbonnementService;
import org.example.stationski.entities.Abonnement;
import org.example.stationski.entities.TypeAbonnement;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class AbonnementCR {
    private final IAbonnementService abonnementService;

    public AbonnementCR(IAbonnementService abonnementService) {
        this.abonnementService = abonnementService;
    }

    @GetMapping("/type/{type}")
    public Set<Abonnement> getAbonnementsByType(@PathVariable TypeAbonnement type) {
        return abonnementService.getSubscriptionByType(type);
    }

    @GetMapping("/dates")
    public List<Abonnement> getAbonnementsByDates(@RequestParam("start") String startDate,
                                                  @RequestParam("end") String endDate) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        return abonnementService.retrieveSubscriptionsByDates(start, end);
    }
}
