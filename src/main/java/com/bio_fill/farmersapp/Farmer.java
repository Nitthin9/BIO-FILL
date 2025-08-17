package com.bio_fill.farmersapp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Farmer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;     // login id for now (simple for farmers)
    private String city;      // farmer’s city/village
    private String password;  // MVP only; we’ll hash later
    private String crop;      // current primary crop (e.g., Wheat)
    private Boolean wantsUpdates = true; // SMS/WhatsApp/app alerts


    // Required empty constructor
    public Farmer() {
    }

    // Constructor with name
    public Farmer(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCrop() {
        return crop;
    }

    public void setCrop(String crop) {
        this.crop = crop;
    }

    public Boolean getWantsUpdates() {
        return wantsUpdates;
    }

    public void setWantsUpdates(Boolean wantsUpdates) {
        this.wantsUpdates = wantsUpdates;
    }


}
