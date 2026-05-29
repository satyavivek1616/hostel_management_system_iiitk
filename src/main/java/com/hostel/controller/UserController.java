package com.hostel.controller;

import com.hostel.model.*;
import com.hostel.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired private CabShareRepository cabShareRepository;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";
        
        model.addAttribute("username", user.getUsername());
        // Add basic stub objects for views here...
        return "user-dashboard";
    }

    @PostMapping("/cab/search")
    public String searchCab(@RequestParam String date, @RequestParam String time, @RequestParam String destination, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        
        LocalDate travelDate = LocalDate.parse(date);
        LocalTime travelTime = LocalTime.parse(time);
        
        // 2-hour buffers
        LocalTime startTime = travelTime.minusHours(2);
        LocalTime endTime = travelTime.plusHours(2);

        // Save current user entry first
        CabShare entry = new CabShare();
        entry.setUser(user);
        entry.setTravelDate(travelDate);
        entry.setTravelTime(travelTime);
        entry.setDestination(destination);
        cabShareRepository.save(entry);

        // Fetch matches
        List<CabShare> matches = cabShareRepository.findMatchingCabs(travelDate, startTime, endTime, user.getId());
        model.addAttribute("matches", matches);
        model.addAttribute("searched", true);
        
        return "user-dashboard";
    }
}