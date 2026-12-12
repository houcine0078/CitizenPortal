package com.example.citizenportal.citizen_identity_service.controller;

import com.example.citizenportal.citizen_identity_service.model.Citizen;
import com.example.citizenportal.citizen_identity_service.repository.CitizenRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/citizens")
public class CitizenController {

    private final CitizenRepository citizenRepository;

    public CitizenController(CitizenRepository citizenRepository) {
        this.citizenRepository = citizenRepository;
    }

    @PostMapping
    public ResponseEntity<?> registerCitizen(@RequestBody Citizen citizen) {
        if (citizenRepository.existsByCin(citizen.getCin())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "Citizen with CIN " + citizen.getCin() + " already exists"));
        }
        Citizen saved = citizenRepository.save(citizen);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Citizen> getAllCitizens() {
        return citizenRepository.findAll();
    }

    @GetMapping("/{cin}")
    public ResponseEntity<Citizen> getCitizenByCin(@PathVariable String cin) {
        return citizenRepository.findByCin(cin)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{cin}/verify")
    public ResponseEntity verifyCitizen(@PathVariable String cin) {
        var optionalCitizen = citizenRepository.findByCin(cin);
        if (optionalCitizen.isPresent()) {
            Citizen citizen = optionalCitizen.get();
            return ResponseEntity.ok(Map.of(
                    "cin", citizen.getCin(),
                    "fullName", citizen.getFullName(),
                    "address", citizen.getAddress(),
                    "city", citizen.getCity(),
                    "verified", citizen.isVerified()
            ));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "cin", cin,
                "verified", false,
                "reason", "CIN not found in registry"
        ));
    }
}