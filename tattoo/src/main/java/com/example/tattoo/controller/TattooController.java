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

import com.example.tattoo.model.Tattoo;
import com.example.tattoo.service.TattooService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tattoos")
public class TattooController {

	private final TattooService tattooService;

	@PostMapping
	public Tattoo salvar(@Valid @RequestBody Tattoo tattoo) {
		return tattooService.createTattoo(tattoo);

	}

	@GetMapping
	public List<Tattoo> buscarTodos() {
		return tattooService.getAllTattoos();
	}

	@GetMapping("/{id}")
	public Tattoo buscarPorId(@PathVariable Long id) {
		return tattooService.getTattooById(id);
	}

	@PutMapping("/{id}")
	public Tattoo atualizarPorId(@PathVariable Long id, @Valid @RequestBody Tattoo tattooAtualizado) {
		return tattooService.updateTattooById(id, tattooAtualizado);
	}

	@DeleteMapping("/{id}")
	public void deleteTattooById(@PathVariable Long id) {
		tattooService.deleteTattooById(id);
	}

}
