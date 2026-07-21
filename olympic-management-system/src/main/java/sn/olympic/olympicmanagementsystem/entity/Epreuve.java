package sn.olympic.olympicmanagementsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "epreuves")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Epreuve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de l'epreuve est obligatoire")
    private String nom;

    @NotNull(message = "La date est obligatoire")
    private LocalDate date;

    private String lieu;

    @ManyToOne
    @JoinColumn(name = "discipline_id")
    private Discipline discipline;
}