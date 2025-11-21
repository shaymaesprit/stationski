package org.example.stationski.entities;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Skieur {
    @Id
    @GeneratedValue
    private Long numSkieur;
    private String nomS;
    private String prenomS;
    private LocalDate dateNaissance;
    private String ville;
    @ManyToMany(mappedBy="Skieurs")
    private Set<Piste> pistes;
    @OneToOne
    private Abonnement abonnement;
    @ManyToOne
    Inscription inscription;

}
