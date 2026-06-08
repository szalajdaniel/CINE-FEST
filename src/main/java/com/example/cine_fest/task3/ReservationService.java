package com.example.cine_fest.task3;

import com.example.cine_fest.FestivalTicket;
import lombok.RequiredArgsConstructor;

import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Random;

@RequiredArgsConstructor
public class ReservationService {
    private final ExternalPaymentRegistry paymentRegistry;
    public void processReservation(CinemaStaff staff, FestivalTicket ticket) {
        CinemaStaff assignedStaff = Optional.ofNullable(staff)
                .filter(s -> s.isOnDuty() && s.getSkillLevel() >=3)
                .orElseGet(() -> CinemaStaff.builder().name("Domyślny Bileter Rezerwowy")
                        .skillLevel(3)
                        .build());
        Optional.ofNullable(assignedStaff).ifPresentOrElse(s -> {

            StringBuilder sb = new StringBuilder(ticket.getSeat());
            String reversedSeat = sb.reverse().toString();
            int randomNumber = new Random().nextInt(1000,9999);
            sb.append(assignedStaff.getName())
                    .append("-")
                    .append(reversedSeat)
                    .append("-")
                    .append(randomNumber);

                    System.out.println("Pomyślna weryfikacja. Kod: " + sb.toString());

                    // Czyszczenie bufora za pomocą .setLength(0)
                    sb.setLength(0);
        },
                () -> {
                    // Rzucenie wymaganego wyjątku
                    throw new NoSuchElementException("Brak dostępnego pracownika (nawet rezerwowego)!");
                }


        );
    }

}
