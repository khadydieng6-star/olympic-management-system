package sn.olympic.olympicmanagementsystem.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.olympic.olympicmanagementsystem.entity.Athlete;
import sn.olympic.olympicmanagementsystem.repository.AthleteRepository;

import java.util.List;

@RestController
@RequestMapping("/api/athletes")
public class AthleteController {

    @Autowired
    private AthleteRepository athleteRepository;

    // Créer un athlète
    @PostMapping
    public ResponseEntity<Athlete> creerAthlete(@Valid @RequestBody Athlete athlete) {
        Athlete nouveauAthlete = athleteRepository.save(athlete);
        return new ResponseEntity<>(nouveauAthlete, HttpStatus.CREATED);
    }

    // Lister tous les athlètes
    @GetMapping
    public List<Athlete> listerAthletes() {
        return athleteRepository.findAll();
    }

    // Voir un athlète par son id
    @GetMapping("/{id}")
    public ResponseEntity<Athlete> voirAthlete(@PathVariable Long id) {
        return athleteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Modifier TOUT un athlète (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Athlete> modifierAthleteComplet(@PathVariable Long id, @Valid @RequestBody Athlete athleteModifie) {
        return athleteRepository.findById(id)
                .map(athlete -> {
                    athlete.setNom(athleteModifie.getNom());
                    athlete.setPrenom(athleteModifie.getPrenom());
                    athlete.setSexe(athleteModifie.getSexe());
                    athlete.setDateNaissance(athleteModifie.getDateNaissance());
                    athlete.setNationalite(athleteModifie.getNationalite());
                    athlete.setDiscipline(athleteModifie.getDiscipline());
                    athlete.setTaille(athleteModifie.getTaille());
                    athlete.setPoids(athleteModifie.getPoids());
                    return ResponseEntity.ok(athleteRepository.save(athlete));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Modifier PARTIELLEMENT un athlète (PATCH)
    @PatchMapping("/{id}")
    public ResponseEntity<Athlete> modifierAthletePartiel(@PathVariable Long id, @RequestBody Athlete athleteModifie) {
        return athleteRepository.findById(id)
                .map(athlete -> {
                    if (athleteModifie.getNom() != null) athlete.setNom(athleteModifie.getNom());
                    if (athleteModifie.getPrenom() != null) athlete.setPrenom(athleteModifie.getPrenom());
                    if (athleteModifie.getSexe() != null) athlete.setSexe(athleteModifie.getSexe());
                    if (athleteModifie.getDateNaissance() != null) athlete.setDateNaissance(athleteModifie.getDateNaissance());
                    if (athleteModifie.getNationalite() != null) athlete.setNationalite(athleteModifie.getNationalite());
                    if (athleteModifie.getDiscipline() != null) athlete.setDiscipline(athleteModifie.getDiscipline());
                    if (athleteModifie.getTaille() != null) athlete.setTaille(athleteModifie.getTaille());
                    if (athleteModifie.getPoids() != null) athlete.setPoids(athleteModifie.getPoids());
                    return ResponseEntity.ok(athleteRepository.save(athlete));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Supprimer un athlète
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerAthlete(@PathVariable Long id) {
        if (!athleteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        athleteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Recherche multicritère
    @GetMapping("/recherche")
    public List<Athlete> rechercherAthletes(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String nationalite,
            @RequestParam(required = false) String discipline,
            @RequestParam(required = false) String sexe) {

        if (nom != null) return athleteRepository.findByNomContainingIgnoreCase(nom);
        if (nationalite != null) return athleteRepository.findByNationaliteContainingIgnoreCase(nationalite);
        if (discipline != null) return athleteRepository.findByDisciplineContainingIgnoreCase(discipline);
        if (sexe != null) return athleteRepository.findBySexe(sexe);

        return athleteRepository.findAll();
    }
}