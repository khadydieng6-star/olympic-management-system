package sn.olympic.olympicmanagementsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.olympic.olympicmanagementsystem.entity.Medaille;
import sn.olympic.olympicmanagementsystem.entity.Resultat;
import sn.olympic.olympicmanagementsystem.repository.ResultatRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MedailleService {

    @Autowired
    private ResultatRepository resultatRepository;

    // Calcule le tableau des médailles, classé par pays
    public List<Map<String, Object>> tableauDesMedailles() {
        List<Resultat> resultats = resultatRepository.findAll();

        // Regrouper les médailles par pays (nationalité de l'athlète)
        Map<String, long[]> compteurParPays = new HashMap<>();
        // index 0 = or, 1 = argent, 2 = bronze

        for (Resultat r : resultats) {
            String pays = r.getAthlete().getNationalite();
            compteurParPays.putIfAbsent(pays, new long[3]);

            if (r.getMedaille() == Medaille.OR) compteurParPays.get(pays)[0]++;
            else if (r.getMedaille() == Medaille.ARGENT) compteurParPays.get(pays)[1]++;
            else if (r.getMedaille() == Medaille.BRONZE) compteurParPays.get(pays)[2]++;
        }

        // Construire la liste de résultats
        List<Map<String, Object>> tableau = new ArrayList<>();
        for (Map.Entry<String, long[]> entry : compteurParPays.entrySet()) {
            long or = entry.getValue()[0];
            long argent = entry.getValue()[1];
            long bronze = entry.getValue()[2];

            Map<String, Object> ligne = new LinkedHashMap<>();
            ligne.put("pays", entry.getKey());
            ligne.put("or", or);
            ligne.put("argent", argent);
            ligne.put("bronze", bronze);
            ligne.put("total", or + argent + bronze);
            tableau.add(ligne);
        }

        // Trier : d'abord par nombre d'or, puis argent, puis bronze (ordre décroissant)
        tableau.sort((a, b) -> {
            int cmpOr = Long.compare((long) b.get("or"), (long) a.get("or"));
            if (cmpOr != 0) return cmpOr;
            int cmpArgent = Long.compare((long) b.get("argent"), (long) a.get("argent"));
            if (cmpArgent != 0) return cmpArgent;
            return Long.compare((long) b.get("bronze"), (long) a.get("bronze"));
        });

        return tableau;
    }
}