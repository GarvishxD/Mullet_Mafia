package com.example.salon.service;

import com.example.salon.barber.Barber;
import jakarta.persistence.*;

@Entity
public class ServiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "barber_id")
    private Barber barber;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double price;

    // Constructors
    public ServiceItem() {}

    public ServiceItem(Barber barber, String name, Double price) {
        this.barber = barber;
        this.name = name;
        this.price = price;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Barber getBarber() { return barber; }
    public void setBarber(Barber barber) { this.barber = barber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
