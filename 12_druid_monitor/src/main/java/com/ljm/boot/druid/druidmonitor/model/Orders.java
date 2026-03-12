package com.ljm.boot.druid.druidmonitor.model;


import lombok.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "orders")
@Data
public class Orders {
    @Id
    private String id;
    private String orderName;


}
