package com.example.tattoo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.tattoo.exception.custom.ResourceNotFoundException;
import com.example.tattoo.model.Appointment;
import com.example.tattoo.repository.AppointmentRepository;

@Service
public class AppointmentService {

	private final AppointmentRepository appointmentRepository;

	public AppointmentService(AppointmentRepository appointmentRepository) {
		this.appointmentRepository = appointmentRepository;
	}

	public List<Appointment> getAllAppointments() {
		return appointmentRepository.findAll();
	}

	public Appointment getAppointmentById(Long id) {
		return appointmentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment não encontrado com id: " + id));
	}

	public Appointment createAppointment(Appointment appointment) {
		return appointmentRepository.save(appointment);
	}

	public Appointment updateAppointmentById(Long id, Appointment appointmentAtualizado) {
		// Busca o agendamento existente, lança exceção se não encontrar
		Appointment existente = appointmentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment não encontrado com id: " + id));

		// Atualiza os campos
		existente.setDataHora(appointmentAtualizado.getDataHora());
		existente.setDescricao(appointmentAtualizado.getDescricao());
		existente.setStatus(appointmentAtualizado.getStatus());

		// Salva e retorna o agendamento atualizado
		return appointmentRepository.save(existente);
	}

	public void deleteAppointmentById(Long id) {
		// Busca o agendamento, lança exceção se não existir
		Appointment existente = appointmentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment não encontrado com id: " + id));

		// Deleta o agendamento
		appointmentRepository.delete(existente);
	}

}