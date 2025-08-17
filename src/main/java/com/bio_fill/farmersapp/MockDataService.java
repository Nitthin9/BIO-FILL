package com.bio_fill.farmersapp;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class MockDataService {

    private final Random random = new Random();

    // Soil pH between 5.5 and 8.0
    public String getSoilPh() {
        double ph = 5.5 + (random.nextDouble() * 2.5);
        return String.format("%.2f", ph);
    }

    // Weather options
    public String getWeather() {
        String[] weatherOptions = {
                "☀️ Sunny",
                "🌦️ Light Rain",
                "⛅ Partly Cloudy",
                "🌧️ Heavy Rain"
        };
        return weatherOptions[random.nextInt(weatherOptions.length)];
    }

    // Crop health
    public String getCropHealth() {
        String[] healthOptions = {
                "🌱 Healthy",
                "⚠️ Needs Water",
                "🪲 Pest Risk",
                "🍂 Nutrient Deficiency"
        };
        return healthOptions[random.nextInt(healthOptions.length)];
    }

    // Delivery status
    public String getDeliveryStatus() {
        String[] deliveryOptions = {
                "🚚 Delivered",
                "📦 In Transit",
                "⏳ Pending",
                "❌ Delayed"
        };
        return deliveryOptions[random.nextInt(deliveryOptions.length)];
    }

    // ✅ Missing method added: Crop recommendation
    public String getCropRecommendation() {
        String[] crops = {
                "🌾 Wheat",
                "🌽 Maize",
                "🥔 Potatoes",
                "🌻 Sunflower"
        };
        return "Recommended Crop: " + crops[random.nextInt(crops.length)];
    }

    // Carbon credits
    public String getCarbonCredits() {
        int credits = random.nextInt(50) + 10;
        return credits + " credits earned";
    }

    // Future planning
    public String getFuturePlanning() {
        String[] plans = {
                "🌱 Rotate crops next season",
                "💧 Install drip irrigation",
                "🧪 Add organic fertilizers",
                "🌿 Introduce cover crops"
        };
        return plans[random.nextInt(plans.length)];
    }
}
