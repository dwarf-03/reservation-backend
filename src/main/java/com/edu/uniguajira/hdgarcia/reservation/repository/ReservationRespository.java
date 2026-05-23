package com.edu.uniguajira.hdgarcia.reservation.repository;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edu.uniguajira.hdgarcia.reservation.entity.ReservationEntity;
import com.edu.uniguajira.hdgarcia.reservation.entity.ReservationStatus;


public interface ReservationRespository extends JpaRepository<ReservationEntity, Long> {

    /**
     * Checks whether a non-cancelled reservation already occupies the given slot.
     *
     * @param date reservation date
     * @param time reservation time
     * @param status status to exclude (typically {@code CANCELLED})
     * @return {@code true} if another active reservation exists at that date and time
     */
    boolean existsByDateAndTimeAndStatusNot(LocalDate date, LocalTime time, ReservationStatus status);

}
