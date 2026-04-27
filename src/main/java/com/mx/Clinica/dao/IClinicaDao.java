package com.mx.Clinica.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Clinica.dominio.Clinica;

@Repository
public interface IClinicaDao extends JpaRepository<Clinica, Integer> {
    // No necesitamos métodos aquí, usaremos el EntityManager en el Service
}