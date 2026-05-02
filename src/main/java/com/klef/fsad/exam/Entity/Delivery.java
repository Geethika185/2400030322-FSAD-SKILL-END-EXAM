package com.klef.fsad.exam.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="fsadendsem")
@Data
public class Delivery 
{
    @Id
    private Long deliveryId;

    private String name;
    private String date;
    private String status;
}