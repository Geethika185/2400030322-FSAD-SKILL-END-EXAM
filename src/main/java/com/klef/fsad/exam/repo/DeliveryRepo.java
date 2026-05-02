package com.klef.fsad.exam.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.fsad.exam.Entity.Delivery;

public interface DeliveryRepo extends JpaRepository<Delivery, Long>{
	
}