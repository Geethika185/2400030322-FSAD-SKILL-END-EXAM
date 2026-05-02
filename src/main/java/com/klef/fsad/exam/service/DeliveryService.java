package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.Entity.Delivery;
import com.klef.fsad.exam.repo.DeliveryRepo;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepo Repo;

    public Delivery addDelivery(Delivery delivery) 
    {
        return Repo.save(delivery);
    }

    public String deleteDelivery(Long id) 
    {
    	Repo.deleteById(id);
		return "Employee Deleted Sucessfully";
    }
}