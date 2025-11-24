package com.example.SOAP.avec.JAX_WS.repositories;

import com.example.SOAP.avec.JAX_WS.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
}
