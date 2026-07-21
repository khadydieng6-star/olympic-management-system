package sn.olympic.olympicmanagementsystem.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.olympic.olympicmanagementsystem.entity.Medaille;
import sn.olympic.olympicmanagementsystem.entity.Resultat;
import sn.olympic.olympicmanagementsystem.repository.ResultatRepository;

import java.util.List;

@RestController
@RequestMapping("/api/resultats")
public class ResultatController {

    @Autowired
    private ResultatRepository resultatRepository;

    // Enregistrer un résultat (la médaille est calculée automatiquement selon le rang)
    @PostMapping
    public ResponseEntity<Resultat> creerResultat(@Valid @RequestBody Resultat resultat) {
        resultat.setMedaille(calculerMedaille(resultat.getRang()));
        Resultat nouveau = resultatRepository.save(resultat);
        return new ResponseEntity<>(nouveau, HttpStatus.CREATED);
    }

    // Lister tous les résultats
    @GetMapping
    public List<Resultat> listerResultats() {
        return resultatRepository.findAll();
    }

    // Voir un résultat par id
    @GetMapping("/{id}")
    public ResponseEntity<Resultat> voirResultat(@PathVariable Long id) {
        return resultatRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Résultats d'un athlète
    @GetMapping("/athlete/{athleteId}")
    public List<Resultat> resultatsParAthlete(@PathVariable Long athleteId) {
        return resultatRepository.findByAthleteId(athleteId);
    }

    // Podium d'une épreuve (les 3 premiers, triés par rang)
    @GetMapping("/epreuve/{epreuveId}/podium")
    public List<Resultat> podiumEpreuve(@PathVariable Long epreuveId) {
        return resultatRepository.findByEpreuveIdOrderByRangAsc(epreuveId)
                .stream()
                .filter(r -> r.getRang() <= 3)
                .toList();
    }

    // Supprimer un résultat
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerResultat(@PathVariable Long id) {
        if (!resultatRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        resultatRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Méthode privée : calcule la médaille selon le rang
    private Medaille calculerMedaille(Integer rang) {
        if (rang == 1) return Medaille.OR;
        if (rang == 2) return Medaille.ARGENT;
        if (rang == 3) return Medaille.BRONZE;
        return Medaille.AUCUNE;
    }
}