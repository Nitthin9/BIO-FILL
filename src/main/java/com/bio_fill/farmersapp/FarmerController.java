package com.example.farmersapp.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class FarmerController {

    // ✅ Homepage (index.html)
    @GetMapping("/")
    public String home() {
        return "index";  // This loads src/main/resources/templates/index.html
    }

    // ✅ Registration Page
    @GetMapping("/register")
    public String registerPage() {
        return "register";  // loads register.html
    }

    // ✅ Handle Registration Form
    @PostMapping("/register")
    public String registerFarmer(@RequestParam String name,
                                 @RequestParam String city,
                                 @RequestParam String crop,
                                 HttpSession session) {
        session.setAttribute("name", name);
        session.setAttribute("city", city);
        session.setAttribute("crop", crop);

        return "success";  // success.html
    }

    // ✅ Dashboard
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        String name = (String) session.getAttribute("name");
        String crop = (String) session.getAttribute("crop");

        model.addAttribute("name", name != null ? name : "Farmer");
        model.addAttribute("soilPH", "6.8");
        model.addAttribute("weather", "⛅ Partly Cloudy, 31°C");
        model.addAttribute("cropHealth", "🌱 Good");
        model.addAttribute("lastDelivery", LocalDate.now().minusDays(5).toString());
        model.addAttribute("nextDelivery", LocalDate.now().plusDays(9).toString());
        model.addAttribute("recommendation", "Apply bio-fertilizer in 2 days; drip irrigation suggested.");
        model.addAttribute("carbonCredits", "Est. 2.4 tCO₂e this season");
        model.addAttribute("nextCrop", crop != null ? crop + " → consider Rotating with Maize" : "Plan your next crop");

        return "dashboard";  // dashboard.html
    }

    // ✅ Crop Recommendation Page
    @GetMapping("/crop")
    public String cropPage() {
        return "crop"; // crop.html
    }

    // ✅ Delivery Page
    @GetMapping("/delivery")
    public String deliveryPage() {
        return "delivery"; // delivery.html
    }

    // ✅ Soil Page
    @GetMapping("/soil")
    public String soilPage() {
        return "soil"; // soil.html
    }

    // ✅ Live Crop Page
    @GetMapping("/livecrop")
    public String liveCropPage() {
        return "livecrop"; // livecrop.html
    }

    // ✅ Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";  // back to index.html
    }
}
