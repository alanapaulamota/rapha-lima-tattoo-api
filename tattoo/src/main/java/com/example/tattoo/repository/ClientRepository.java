package com.example.tattoo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tattoo.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

	boolean existsByEmail(String email);

}
