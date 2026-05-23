package com.edu.uniguajira.hdgarcia.reservation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * JPA entity representing a customer reservation.
 */
@Entity
public class ReservationEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String customerName;

	private LocalDate date;

	private LocalTime time;

	private String service;

	@Enumerated(EnumType.STRING)
	private ReservationStatus status;
	/**
	 * Required by JPA.
	 */
	protected ReservationEntity() {
	}

	/**
	 * Creates a new reservation with the given data.
	 *
	 * @param customerName guest name
	 * @param date         reservation date
	 * @param time         reservation time
	 * @param service      booked service
	 * @param status       initial reservation status
	 */
	public ReservationEntity(
			String customerName,
			LocalDate date,
			LocalTime time,
			String service,
			ReservationStatus status) {
		this.customerName = customerName;
		this.date = date;
		this.time = time;
		this.service = service;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getTime() {
		return time;
	}

	public void setTime(LocalTime time) {
		this.time = time;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public ReservationStatus getStatus() {
		return status;
	}

	public void setStatus(ReservationStatus status) {
		this.status = status;
	}
}
