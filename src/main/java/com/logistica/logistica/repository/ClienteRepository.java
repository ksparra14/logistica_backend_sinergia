package com.logistica.logistica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.logistica.logistica.entity.Cliente;


public interface ClienteRepository extends JpaRepository<Cliente, Long>{

}
