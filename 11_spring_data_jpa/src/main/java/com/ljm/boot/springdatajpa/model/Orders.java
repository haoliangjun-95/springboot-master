package com.ljm.boot.springdatajpa.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "orders")
@Data
public class Orders  {
    @Id
    private String id;
    private String orderName;

}
