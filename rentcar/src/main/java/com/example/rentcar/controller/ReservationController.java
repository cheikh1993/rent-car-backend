package com.example.rentcar.controller;

import com.example.rentcar.model.Reservation;
import com.example.rentcar.service.ReservationService;
import com.example.rentcar.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/v1/reservation")
public class ReservationController {
    private final ReservationService reservationService;
    private final UserService userService;

    public ReservationController(ReservationService reservationService, UserService userService) {
        this.reservationService = reservationService;
        this.userService = userService;
    }


    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations(){
        List<Reservation> reservations = reservationService.getReservations();
        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
        return reservationService.getReservation(id);
    }

    @PostMapping("/add")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.createReservation(reservation);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Reservation> updateReservation(@PathVariable Long id, @RequestBody Reservation reservation) {
                reservation.setId(id);
        return reservationService.updateReservation(reservation);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteReservation(@RequestBody Long id) {
        return reservationService.deleteReservation(id);
    }

    @GetMapping("/user/{userId}")
    public  ResponseEntity<List<Reservation>> getReservationsByUserId(@PathVariable Long userId) {
        List<Reservation> reservations = reservationService.findReservationByIdUser(userId);
        return ResponseEntity.ok(reservations);
    }

}




    

