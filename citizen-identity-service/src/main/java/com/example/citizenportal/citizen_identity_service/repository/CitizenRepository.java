package com.example.citizenportal.citizen_identity_service.repository;

import com.example.citizenportal.citizen_identity_service.model.Citizen;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface CitizenRepository extends MongoRepository<Citizen, String> {
    Optional<Citizen> findByCin(String cin);
    boolean existsByCin(String cin);
}