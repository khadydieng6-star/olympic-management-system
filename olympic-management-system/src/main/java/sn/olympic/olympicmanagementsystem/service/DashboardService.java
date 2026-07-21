package sn.olympic.olympicmanagementsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.olympic.olympicmanagementsystem.entity.Medaille;
import sn.olympic.olympicmanagementsystem.entity.Resultat;
import sn.olympic.olympicmanagementsystem.repository.AthleteRepository;
import sn.olympic.olympicmanagementsystem.repository.ResultatRepository;

import java.util.*;

@Service
public class DashboardService {

    @Autowired
    private AthleteRepository athleteRepository;

    @Autowired
    private ResultatRepository resultatRepository;

    // Nombre total d'athlètes
    public long nombreTotalAthletes() {
        return athleteRepository.count();
    }

    // Nombre de pays participants (nationalités distinctes des athlètes)
    public long nombrePaysParticipants() {
        return athleteRepository.findAll().stream()
                .map(a -> a.getNationalite())
                .distinct()
                .count();
    }

    // Nombre de médailles attribuées, par type
    public Map<String, Long> nombreMedaillesParType() {
        List<Resultat> resultats = resultatRepository.findAll();
        long or = resultats.stream().filter(r -> r.getMedaille() == Medaille.OR).count();
        long argent = resultats.stream().filter(r -> r.getMedaille() == Medaille.ARGENT).count();
        long bronze = resultats.stream().filter(r -> r.getMedaille() == Medaille.BRONZE).count();

        Map<String, Long> map = new LinkedHashMap<>();
        map.put("or", or);
        map.put("argent", argent);
        map.put("bronze", bronze);
        return map;
    }

    // Classement des pays par points (Or=7, Argent=4, Bronze=1)
    public List<Map<String, Object>> classementParPoints() {
        List<Resultat> resultats = resultatRepository.findAll();
        Map<String, Long> pointsParPays = new HashMap<>();

        for (Resultat r : resultats) {
            String pays = r.getAthlete().getNationalite();
            pointsParPays.putIfAbsent(pays, 0L);

            long points = 0;
            if (r.getMedaille() == Medaille.OR) points = 7;
            else if (r.getMedaille() == Medaille.ARGENT) points = 4;
            else if (r.getMedaille() == Medaille.BRONZE) points = 1;

            pointsParPays.put(pays, pointsParPays.get(pays) + points);
        }

        List<Map<String, Object>> classement = new ArrayList<>();
        for (Map.Entry<String, Long> entry : pointsParPays.entrySet()) {
            Map<String, Object> ligne = new LinkedHashMap<>();
            ligne.put("pays", entry.getKey());
            ligne.put("points", entry.getValue());
            classement.add(ligne);
        }

        classement.sort((a, b) -> Long.compare((long) b.get("points"), (long) a.get("points")));
        return classement;
    }

    // Nombre de médaillés (athlètes ayant au moins une médaille) par pays
    public Map<String, Long> nombreMedaillesParPays() {
        List<Resultat> resultats = resultatRepository.findAll();
        Map<String, Long> compteur = new HashMap<>();

        for (Resultat r : resultats) {
            if (r.getMedaille() != Medaille.AUCUNE) {
                String pays = r.getAthlete().getNationalite();
                compteur.put(pays, compteur.getOrDefault(pays, 0L) + 1);
            }
        }
        return compteur;
    }
}