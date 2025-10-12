package com.example.schedule.adapters.model;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToMany(mappedBy = "client")
    private List<Schedule> schedules;

    private String name;

    @Column(nullable = true)
    private String phone;

    @Column(nullable = true)
    private String email;

    protected Client() {}

    public Client(String name, String email, String phone) {
        if ((phone == null || phone.isEmpty()) && (email == null || email.isEmpty())) {
            throw new IllegalArgumentException("You must define at least one contact way.");
        }

        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return String.format(
            "Customer[id=%d, name='%s', email='%s', phone='%s']",
            id, name, email, phone);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Optional<String> getPhone() {
        return Optional.ofNullable(phone);
    }

    public Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }
}
