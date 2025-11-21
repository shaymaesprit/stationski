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
public class Moniteur {
    @Id
    @GeneratedValue
    private Long numMoniteur;
    private String nomM;
    private String prenomM;
    private LocalDate dateRecu;
    @OneToMany
    private Set<Cours> Cours;
}
