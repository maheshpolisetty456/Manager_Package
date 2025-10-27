package com.example.demo.Respository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Manager;

public interface ManagerRepository extends JpaRepository<Manager,Long>{

//	boolean existsByEmail(String email);
}
