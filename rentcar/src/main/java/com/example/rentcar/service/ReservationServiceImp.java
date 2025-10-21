package com.example.rentcar.service;

import com.example.rentcar.model.Reservation;
import com.example.rentcar.repository.ReservationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationServiceImp implements ReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationServiceImp(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }


    @Override
    public Reservation createReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getReservations() {
        return reservationRepository.findAll();
    }


    @Override
    public ResponseEntity<Reservation> getReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id).orElse(null);

        return ResponseEntity.ok(reservation);
    }

    @Override
    public ResponseEntity<Reservation> updateReservation(Reservation reservation) {
        Reservation reservationUpdate = reservationRepository.save(reservation);
        return ResponseEntity.ok(reservationUpdate);
    }

    @Override
    public ResponseEntity<String> deleteReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id).orElse(null);
        if (reservation != null) {
            reservationRepository.delete(reservation);
            ResponseEntity.ok("Reservation deleted");
        }else {
            ResponseEntity.noContent().build();
        }
        return null;
    }



    public List<Reservation> findReservationByIdUser(Long userId) {
        return reservationRepository.findByUserId(userId);
    }


}
