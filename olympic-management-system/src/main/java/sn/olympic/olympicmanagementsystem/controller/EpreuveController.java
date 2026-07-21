package sn.olympic.olympicmanagementsystem.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.olympic.olympicmanagementsystem.entity.Epreuve;
import sn.olympic.olympicmanagementsystem.repository.EpreuveRepository;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/epreuves")
public class EpreuveController {

    @Autowired
    private EpreuveRepository epreuveRepository;

    // Créer une épreuve
    @PostMapping
    public ResponseEntity<Epreuve> creerEpreuve(@Valid @RequestBody Epreuve epreuve) {
        Epreuve nouvelle = epreuveRepository.save(epreuve);
        return new ResponseEntity<>(nouvelle, HttpStatus.CREATED);
    }

    // Lister toutes les épreuves
    @GetMapping
    public List<Epreuve> listerEpreuves() {
        return epreuveRepository.findAll();
    }

    // Voir une épreuve par id
    @GetMapping("/{id}")
    public ResponseEntity<Epreuve> voirEpreuve(@PathVariable Long id) {
        return epreuveRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Modifier une épreuve
    @PutMapping("/{id}")
    public ResponseEntity<Epreuve> modifierEpreuve(@PathVariable Long id, @Valid @RequestBody Epreuve epreuveModifiee) {
        return epreuveRepository.findById(id)
                .map(epreuve -> {
                    epreuve.setNom(epreuveModifiee.getNom());
                    epreuve.setDate(epreuveModifiee.getDate());
                    epreuve.setLieu(epreuveModifiee.getLieu());
                    epreuve.setDiscipline(epreuveModifiee.getDiscipline());
                    return ResponseEntity.ok(epreuveRepository.save(epreuve));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Supprimer une épreuve
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerEpreuve(@PathVariable Long id) {
        if (!epreuveRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        epreuveRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Recherche par date
    @GetMapping("/recherche/date")
    public List<Epreuve> rechercherParDate(@RequestParam("date") String date) {
        return epreuveRepository.findByDate(LocalDate.parse(date));
    }

    // Recherche par discipline
    @GetMapping("/recherche/discipline")
    public List<Epreuve> rechercherParDiscipline(@RequestParam("nom") String nomDiscipline) {
        return epreuveRepository.findByDiscipline_NomContainingIgnoreCase(nomDiscipline);
    }
}