package com.example.tattoo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tattoo.model.Client;
import com.example.tattoo.service.ClientService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@CrossOrigin
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

	private final ClientService clientService;

	// CREATE
	@PostMapping
	public ResponseEntity<Client> salvar(@Valid @RequestBody Client client) {
		Client salvo = clientService.createClient(client);
		return ResponseEntity.status(201).body(salvo);
	}

	// READ ALL
	@GetMapping
	public List<Client> buscarTodos() {
		return clientService.getAllClients();
	}

	// READ BY ID
	@GetMapping("/{id}")
	public Client buscarPorId(@PathVariable Long id) {
		return clientService.getClientById(id);
	}

	// UPDATE
	@PutMapping("/{id}")
	public Client atualizarPorId(@PathVariable Long id, @Valid @RequestBody Client clientAtualizado) {
		return clientService.updateClientById(id, clientAtualizado);
	}

	// DELETE
	@DeleteMapping("/{id}")
	public void deleteClientById(@PathVariable Long id) {
		clientService.deleteClientById(id);
	}
}
