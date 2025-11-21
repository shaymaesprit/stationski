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
public class Cours {
    @Id
    @GeneratedValue
    private Long numCours;
    private int niveau ;
    private  Float prix;
    private int creneau;
    @Enumerated(EnumType.STRING)
    private TypeCours typeCours;
    @Enumerated(EnumType.STRING)
    private Support support;
    @OneToMany( mappedBy="cours")
    private Set<Inscription> Inscription;

}
