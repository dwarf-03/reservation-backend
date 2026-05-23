package com.edu.uniguajira.hdgarcia.reservation.service;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edu.uniguajira.hdgarcia.reservation.entity.ReservationEntity;
import com.edu.uniguajira.hdgarcia.reservation.entity.ReservationStatus;
import com.edu.uniguajira.hdgarcia.reservation.exception.BusinessRuleViolationException;
import com.edu.uniguajira.hdgarcia.reservation.repository.ReservationRespository;

/**
 * Application service for reservation business operations.
 */
@Service
@Transactional
public class ReservationService {

	private final ReservationRespository reservationRepository;

	/**
	 * @param reservationRepository persistence access for reservations
	 */
	public ReservationService(ReservationRespository reservationRepository) {
		this.reservationRepository = reservationRepository;
	}

	/**
	 * Creates a reservation only when no other active reservation exists at the same date and time.
	 *
	 * @param customerName guest name
	 * @param date         reservation date
	 * @param time         reservation time
	 * @param service      booked service
	 * @return the persisted reservation
	 * @throws BusinessRuleViolationException when the date and time slot is already taken
	 */
	public ReservationEntity createReservation(
			String customerName,
			LocalDate date,
			LocalTime time,
			String service) {
		if (reservationRepository.existsByDateAndTimeAndStatusNot(date, time, ReservationStatus.CANCELLED)) {
			throw new BusinessRuleViolationException(
					"A reservation already exists for date " + date + " at time " + time);
		}

		var reservation = new ReservationEntity(
				customerName,
				date,
				time,
				service,
				ReservationStatus.CONFIRMED);

		return reservationRepository.save(reservation);
	}

	/**
	 * Cancels an existing reservation by its identifier.
	 *
	 * @param id reservation identifier
	 * @throws BusinessRuleViolationException when the reservation does not exist or is already cancelled
	 */
	public void cancelReservation(Long id) {
		var reservation = reservationRepository.findById(id)
				.orElseThrow(() -> new BusinessRuleViolationException(
						"Reservation not found with id: " + id));

		if (reservation.getStatus() == ReservationStatus.CANCELLED) {
			throw new BusinessRuleViolationException(
					"Reservation with id " + id + " is already cancelled");
		}

		reservation.setStatus(ReservationStatus.CANCELLED);
		reservationRepository.save(reservation);
	}
}
