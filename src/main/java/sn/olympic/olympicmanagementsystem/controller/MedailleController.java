package sn.olympic.olympicmanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.olympic.olympicmanagementsystem.service.MedailleService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/medailles")
public class MedailleController {

    @Autowired
    private MedailleService medailleService;

    // Tableau des médailles, classé par pays
    @GetMapping("/tableau")
    public List<Map<String, Object>> tableauDesMedailles() {
        return medailleService.tableauDesMedailles();
    }
}