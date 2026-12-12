package com.example.citizenportal.citizen_identity_service.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "citizens")
public class Citizen {

    @Id
    private String id;

    @Indexed(unique = true)
    private String cin;

    private String fullName;
    private String address;
    private String city;
    private boolean verified;

    public Citizen() {
    }

    public Citizen(String cin, String fullName, String address, String city, boolean verified) {
        this.cin = cin;
        this.fullName = fullName;
        this.address = address;
        this.city = city;
        this.verified = verified;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
}