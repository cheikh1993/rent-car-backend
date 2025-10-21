package com.example.rentcar.service;

import com.example.rentcar.model.Reservation;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ReservationService {

    Reservation createReservation(Reservation reservation);
   List<Reservation> getReservations();
   ResponseEntity<Reservation> getReservation(Long id);

   ResponseEntity<Reservation> updateReservation(Reservation reservation);
   ResponseEntity<String> deleteReservation(Long id);
    List<Reservation> findReservationByIdUser(Long userId);
}
