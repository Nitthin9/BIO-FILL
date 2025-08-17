package com.example.farmingapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CropController {

    // Show the crop update form
    @GetMapping("/livecrop")
    public String showCropForm() {
        return "livecrop";
    }

    // Handle form submission
    @PostMapping("/livecrop")
    public String handleCropUpdate(
            @RequestParam("cropName") String cropName,
            @RequestParam("growthStage") String growthStage,
            @RequestParam("remarks") String remarks,
            Model model) {

        // This is just printing to console for now.
        System.out.println("🌾 Crop Name: " + cropName);
        System.out.println("📈 Growth Stage: " + growthStage);
        System.out.println("📝 Remarks: " + remarks);

        // For now we redirect back to the form with a success message.
        model.addAttribute("message", "Crop update submitted successfully!");
        return "livecrop";
    }
}
