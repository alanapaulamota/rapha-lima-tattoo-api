package com.example.tattoo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tattoo.model.Tattoo;

public interface TattooRepository extends JpaRepository<Tattoo, Long> {

}
