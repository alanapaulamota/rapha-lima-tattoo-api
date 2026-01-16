package com.example.tattoo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tattoo.model.Appointment;
import com.example.tattoo.service.AppointmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appointments")
public class AppointmentController {

	private final AppointmentService appointmentService;

	// CREATE
	@PostMapping
	public Appointment salvar(@Valid @RequestBody Appointment appointment) {
		return appointmentService.createAppointment(appointment);
	}

	// READ ALL
	@GetMapping
	public List<Appointment> buscarTodos() {
		return appointmentService.getAllAppointments();
	}

	// READ BY ID
	@GetMapping("/{id}")
	public Appointment buscarPorId(@PathVariable Long id) {
		return appointmentService.getAppointmentById(id);
	}

	// UPDATE
	@PutMapping("/{id}")
	public Appointment atualizarPorId(@PathVariable Long id, @Valid @RequestBody Appointment appointmentAtualizado) {

		return appointmentService.updateAppointmentById(id, appointmentAtualizado);
	}

	// DELETE
	@DeleteMapping("/{id}")
	public void deleteAppointmentById(@PathVariable Long id) {
		appointmentService.deleteAppointmentById(id);
	}
}