package sn.olympic.olympicmanagementsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "resultats")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resultat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "L'athlete est obligatoire")
    @ManyToOne
    @JoinColumn(name = "athlete_id")
    private Athlete athlete;

    @NotNull(message = "L'epreuve est obligatoire")
    @ManyToOne
    @JoinColumn(name = "epreuve_id")
    private Epreuve epreuve;

    private String performance;

    @NotNull(message = "Le rang est obligatoire")
    private Integer rang;

    @Enumerated(EnumType.STRING)
    private Medaille medaille;
}