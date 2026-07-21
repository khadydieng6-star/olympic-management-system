package sn.olympic.olympicmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.olympic.olympicmanagementsystem.entity.Discipline;

public interface DisciplineRepository extends JpaRepository<Discipline, Long> {
}