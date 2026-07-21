package sn.olympic.olympicmanagementsystem.repository;

import sn.olympic.olympicmanagementsystem.entity.Resultat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultatRepository extends JpaRepository<Resultat, Long> {

    List<Resultat> findByEpreuveId(Long epreuveId);

    List<Resultat> findByAthleteId(Long athleteId);

    List<Resultat> findByEpreuveIdOrderByRangAsc(Long epreuveId);
}