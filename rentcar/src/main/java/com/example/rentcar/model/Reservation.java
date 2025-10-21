package com.example.rentcar.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;


@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Date startDate;
    private Date endDate;

    private String status;

    private Double totalAmount;

    private Date dateReservation;

    private String pick_upLocation;


    @ManyToOne
    @JoinColumn(name = "id_user",referencedColumnName = "id")
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "id_car")
    private Car car;


    @OneToMany(mappedBy = "reservation")
    @JsonIgnore
    @JsonManagedReference
    private Set<Payments> payments = new HashSet<>();
    public Reservation() {
    }



    public Reservation(Long id, Date startDate, Date endDate, String status, Double totalAmount, Date dateReservation, String pick_upLocation, UserEntity user, Car car, Set<Payments> payments) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.totalAmount = totalAmount;
        this.dateReservation = dateReservation;
        this.pick_upLocation = pick_upLocation;
        this.user = user;
        this.car = car;
        this.payments = payments;
    }

    public Date getDateReservation() {
        return dateReservation;
    }

    public void setDateReservation(Date dateReservation) {
        this.dateReservation = dateReservation;
    }

    public String getPick_upLocation() {
        return pick_upLocation;
    }

    public void setPick_upLocation(String pick_upLocation) {
        this.pick_upLocation = pick_upLocation;
    }

    public Set<Payments> getPayments() {
        return payments;
    }

    public void setPayments(Set<Payments> payments) {
        this.payments = payments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }
}
