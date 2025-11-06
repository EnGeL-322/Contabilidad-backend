package com.example.contabilidadbackend.repo;


import com.example.contabilidadbackend.domain.Asiento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AsientoRepo extends JpaRepository<Asiento, Long> {}
