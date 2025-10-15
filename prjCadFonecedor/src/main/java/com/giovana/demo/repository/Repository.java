package com.giovana.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giovana.demo.entities.Fornecedor;

public interface Repository extends JpaRepository<Fornecedor, Integer> {

}