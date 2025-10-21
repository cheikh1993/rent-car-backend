package com.example.rentcar.model;


import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Payments {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Integer amount;

    private Date payementDate;

    private Date paymentMethod;

    @ManyToOne
    @JoinColumn(name = "id_reservation", referencedColumnName = "id")
    private Reservation reservation;

    public Payments() {
    }

    public Payments(Long id, Integer amount, Date payementDate, Date paymentMethod, Reservation reservation) {
        this.id = id;
        this.amount = amount;
        this.payementDate = payementDate;
        this.paymentMethod = paymentMethod;
        this.reservation = reservation;
    }

    public Long getId() {

        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public Date getPayementDate() {
        return payementDate;
    }

    public void setPayementDate(Date payementDate) {
        this.payementDate = payementDate;
    }

    public Date getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(Date paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }
}
