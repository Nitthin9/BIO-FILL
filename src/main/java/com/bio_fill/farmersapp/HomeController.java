package com.bio_fill.farmersapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class HomeController {

    @Autowired
    private FarmerRepository farmerRepository;

    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    @PostMapping("/submit-name")
    public String submitFarmerName(@RequestParam("name") String name, Model model) {
        // Save to DB
        Farmer farmer = new Farmer(name);
        farmerRepository.save(farmer);

        // Send name to greeting page
        model.addAttribute("farmerName", name);
        return "dashboard";
    }
    @GetMapping("/farmers")
    public String listFarmers(Model model) {
        model.addAttribute("farmers", farmerRepository.findAll());
        return "farmers";

}
    @GetMapping("/crop")
    public String cropRecommendations() {
        return "crop";
    }
    @GetMapping("/soil")
    public String soilPage() {
        return "soil";
    }
    @GetMapping("/delivery")
    public String showDeliveryPage() {
        return "delivery";
    }
    @GetMapping("/livecrop")
    public String showCropForm() {
        return "livecrop"; // this must match your HTML filename
    }

}
