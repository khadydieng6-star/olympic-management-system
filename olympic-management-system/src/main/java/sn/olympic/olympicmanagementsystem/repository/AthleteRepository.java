package sn.olympic.olympicmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.olympic.olympicmanagementsystem.entity.Athlete;

import java.util.List;

public interface AthleteRepository extends JpaRepository<Athlete, Long> {

    List<Athlete> findByNomContainingIgnoreCase(String nom);

    List<Athlete> findByNationaliteContainingIgnoreCase(String nationalite);

    List<Athlete> findByDisciplineContainingIgnoreCase(String discipline);

    List<Athlete> findBySexe(String sexe);
}