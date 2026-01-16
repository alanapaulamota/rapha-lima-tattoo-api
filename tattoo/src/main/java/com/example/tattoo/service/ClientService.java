package com.example.tattoo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.tattoo.exception.custom.EmailAlreadyExistsException;
import com.example.tattoo.exception.custom.ResourceNotFoundException;
import com.example.tattoo.model.Client;
import com.example.tattoo.repository.ClientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClientService {

	private final ClientRepository clientRepository;

	// CREATE
	public Client createClient(Client client) {

		if (clientRepository.existsByEmail(client.getEmail())) {
			throw new EmailAlreadyExistsException("Email já existente", client.getEmail());
		}

		return clientRepository.save(client);
	}

	// READ ALL
	public List<Client> getAllClients() {
		return clientRepository.findAll();
	}

	// READ BY ID
	public Client getClientById(Long id) {
		return clientRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado", id));
	}

	// UPDATE
	public Client updateClientById(Long id, Client clientAtualizado) {

		Client clienteExistente = clientRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado", id));

		// verifica email duplicado (se mudou)
		if (!clienteExistente.getEmail().equals(clientAtualizado.getEmail())
				&& clientRepository.existsByEmail(clientAtualizado.getEmail())) {

			throw new EmailAlreadyExistsException("Email já existente", clientAtualizado.getEmail());
		}

		clienteExistente.setNome(clientAtualizado.getNome());
		clienteExistente.setEmail(clientAtualizado.getEmail());
		clienteExistente.setTelefone(clientAtualizado.getTelefone());

		return clientRepository.save(clienteExistente);
	}

	// DELETE
	public void deleteClientById(Long id) {

		if (!clientRepository.existsById(id)) {
			throw new ResourceNotFoundException("Cliente não encontrado", id);
		}

		clientRepository.deleteById(id);
	}
}
