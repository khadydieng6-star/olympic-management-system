package sn.olympic.olympicmanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.olympic.olympicmanagementsystem.service.DashboardService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // Nombre total d'athlètes
    @GetMapping("/athletes/total")
    public long nombreTotalAthletes() {
        return dashboardService.nombreTotalAthletes();
    }

    // Nombre de pays participants
    @GetMapping("/pays/total")
    public long nombrePaysParticipants() {
        return dashboardService.nombrePaysParticipants();
    }

    // Nombre de médailles par type (or, argent, bronze)
    @GetMapping("/medailles/total")
    public Map<String, Long> nombreMedaillesParType() {
        return dashboardService.nombreMedaillesParType();
    }

    // Classement des pays par points (or=7, argent=4, bronze=1)
    @GetMapping("/classement/points")
    public List<Map<String, Object>> classementParPoints() {
        return dashboardService.classementParPoints();
    }

    // Nombre de médaillés par pays
    @GetMapping("/medailles/par-pays")
    public Map<String, Long> nombreMedaillesParPays() {
        return dashboardService.nombreMedaillesParPays();
    }
}