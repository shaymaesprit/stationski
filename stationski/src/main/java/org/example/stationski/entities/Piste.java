package org.example.stationski.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Builder

public class Piste {
    @Id
    @GeneratedValue
    private Long numPiste;
    private String nomPiste;
    private int longueur;
    private int pente;
    @Enumerated(EnumType.STRING)
    private Couleur couleur;
    @ManyToMany
    private Set<Skieur> Skieurs;

}
