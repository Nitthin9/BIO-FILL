package com.bio_fill.farmersapp;

import org.springframework.stereotype.Service;

@Service
public class RecommendationService {

    public String generateRecommendations(Farmer farmer) {
        String crop = farmer.getCrop().toLowerCase();

        switch (crop) {
            case "wheat":
                return "Apply nitrogen-rich fertilizer next week. Monitor soil moisture daily.";
            case "rice":
                return "Maintain standing water up to 5cm. Add potassium before flowering.";
            case "maize":
                return "Check for pests early. Apply phosphorus-rich fertilizer in 7 days.";
            default:
                return "Ensure proper irrigation. Apply balanced NPK fertilizer in 10 days.";
        }
    }
}
