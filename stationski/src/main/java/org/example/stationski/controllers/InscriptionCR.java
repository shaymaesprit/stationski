package org.example.stationski.controllers;

import org.example.stationski.Services.Interface.IInscriptionService;
import org.example.stationski.entities.Inscription;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionCR {

        private final IInscriptionService inscriptionService;

        public InscriptionCR(IInscriptionService inscriptionService) {
            this.inscriptionService = inscriptionService;
        }

        @PostMapping("/add/skieur/{numSkieur}")
        public Inscription addRegistrationToSkier(@RequestBody Inscription inscription,
                                                  @PathVariable Long numSkieur) {
            return inscriptionService.addRegistrationAndAssignToSkier(inscription, numSkieur);
        }

        @PostMapping("/assign-course/{numRegistration}/{numCourse}")
        public Inscription assignRegistrationToCourse(@PathVariable Long numRegistration,
                                                      @PathVariable Long numCourse) {
            return inscriptionService.assignRegistrationToCourse(numRegistration, numCourse);
        }

        @PostMapping("/add/skieur-course/{numSkieur}/{numCours}")
        public Inscription addRegistrationToSkierAndCourse(@RequestBody Inscription inscription,
                                                           @PathVariable Long numSkieur,
                                                           @PathVariable Long numCours) {
            return inscriptionService.addRegistrationAndAssignToSkierAndCourse(inscription, numSkieur, numCours);
        }
    }

}
