package com.example.tattoo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tattoo.model.Appointment;


public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
