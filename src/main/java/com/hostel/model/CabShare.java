package com.hostel.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class CabShare {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    private User user;
    
    private LocalDate travelDate;
    private LocalTime travelTime;
    private String destination;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public LocalDate getTravelDate() { return travelDate; }
    public void setTravelDate(LocalDate travelDate) { this.travelDate = travelDate; }
    public LocalTime getTravelTime() { return travelTime; }
    public void setTravelTime(LocalTime travelTime) { this.travelTime = travelTime; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}