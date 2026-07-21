package sn.olympic.olympicmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.olympic.olympicmanagementsystem.entity.Epreuve;

import java.time.LocalDate;
import java.util.List;

public interface EpreuveRepository extends JpaRepository<Epreuve, Long> {

    List<Epreuve> findByDate(LocalDate date);

    List<Epreuve> findByDiscipline_NomContainingIgnoreCase(String nomDiscipline);
}