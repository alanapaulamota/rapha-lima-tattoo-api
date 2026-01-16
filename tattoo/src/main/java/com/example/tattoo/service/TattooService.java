package com.example.tattoo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.tattoo.model.Tattoo;
import com.example.tattoo.repository.TattooRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TattooService {

    private final TattooRepository tattooRepository;

    // GET ALL
    public List<Tattoo> getAllTattoos() {
        return tattooRepository.findAll();
    }

    // GET BY ID
    public Tattoo getTattooById(Long id) {
        return tattooRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tattoo não encontrado com id: " + id));
    }

    // CREATE
    public Tattoo createTattoo(Tattoo tattoo) {
        return tattooRepository.save(tattoo);
    }

    // UPDATE
    public Tattoo updateTattooById(Long id, Tattoo tattooAtualizado) {
        Tattoo existente = tattooRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tattoo não encontrado com id: " + id));

        existente.setNomeServico(tattooAtualizado.getNomeServico());
        existente.setPreco(tattooAtualizado.getPreco());
        existente.setDescricao(tattooAtualizado.getDescricao());
        existente.setDuracaoEmMinutos(tattooAtualizado.getDuracaoEmMinutos());

        return tattooRepository.save(existente);
    }

    // DELETE
    public void deleteTattooById(Long id) {
        if (!tattooRepository.existsById(id)) {
            throw new EntityNotFoundException("Tattoo não encontrado com id: " + id);
        }
        tattooRepository.deleteById(id);
    }
}
