package sn.olympic.olympicmanagementsystem.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.olympic.olympicmanagementsystem.entity.Athlete;
import sn.olympic.olympicmanagementsystem.entity.Discipline;
import sn.olympic.olympicmanagementsystem.repository.AthleteRepository;
import sn.olympic.olympicmanagementsystem.repository.DisciplineRepository;

import java.util.List;

@RestController
@RequestMapping("/api/disciplines")
public class DisciplineController {

    @Autowired
    private DisciplineRepository disciplineRepository;

    @Autowired
    private AthleteRepository athleteRepository;

    // Créer une discipline
    @PostMapping
    public ResponseEntity<Discipline> creerDiscipline(@Valid @RequestBody Discipline discipline) {
        Discipline nouvelle = disciplineRepository.save(discipline);
        return new ResponseEntity<>(nouvelle, HttpStatus.CREATED);
    }

    // Lister toutes les disciplines
    @GetMapping
    public List<Discipline> listerDisciplines() {
        return disciplineRepository.findAll();
    }

    // Voir une discipline par id
    @GetMapping("/{id}")
    public ResponseEntity<Discipline> voirDiscipline(@PathVariable Long id) {
        return disciplineRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Modifier une discipline
    @PutMapping("/{id}")
    public ResponseEntity<Discipline> modifierDiscipline(@PathVariable Long id, @Valid @RequestBody Discipline disciplineModifiee) {
        return disciplineRepository.findById(id)
                .map(discipline -> {
                    discipline.setNom(disciplineModifiee.getNom());
                    discipline.setDescription(disciplineModifiee.getDescription());
                    return ResponseEntity.ok(disciplineRepository.save(discipline));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Supprimer une discipline
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerDiscipline(@PathVariable Long id) {
        if (!disciplineRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        disciplineRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Consulter les athlètes d'une discipline (recherche par nom de discipline)
    @GetMapping("/{nomDiscipline}/athletes")
    public List<Athlete> athletesDeLaDiscipline(@PathVariable String nomDiscipline) {
        return athleteRepository.findByDisciplineContainingIgnoreCase(nomDiscipline);
    }
}