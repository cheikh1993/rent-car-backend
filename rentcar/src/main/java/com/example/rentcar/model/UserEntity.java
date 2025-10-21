package com.example.rentcar.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.criteria.Order;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
public class UserEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String email;

    @JsonIgnore
    private String password;

    private String profilePic;
    private String address;

    @ManyToOne
    @JoinColumn(name = "id_role", referencedColumnName = "id", nullable = false)
    private RoleEntity role;

    public UserEntity() {
    }

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private Set<Car> car = new HashSet<>();

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private Set<Reservation> reservations = new HashSet<>();

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private Set<Review> reviews = new HashSet<>();


    public UserEntity(Long id, String nom, String phone, String email, String password, String profilePic, String address, RoleEntity role, Set<Car> car, Set<Reservation> reservations, Set<Review> reviews) {
        this.id = id;
        this.nom = nom;
        this.phone = phone;
        this.email = email;
        this.password = password;
        this.profilePic = profilePic;
        this.address = address;
        this.role = role;
        this.car = car;
        this.reservations = reservations;
        this.reviews = reviews;
    }

    public RoleEntity getRole() {
        return role;
    }

    public void setRole(RoleEntity role) {
        this.role = role;
    }

    public Set<Review> getReviews() {
        return reviews;
    }

    public void setReviews(Set<Review> reviews) {
        this.reviews = reviews;
    }

    public Set<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(Set<Reservation> reservations) {
        this.reservations = reservations;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getProfilePic() {
        return profilePic;
    }

    public void setProfilePic(String profilePic) {
        this.profilePic = profilePic;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Car> getCar() {
        return car;
    }

    public void setCar(Set<Car> car) {
        this.car = car;
    }


    public enum Role {
        USER, ADMIN
    }
}
