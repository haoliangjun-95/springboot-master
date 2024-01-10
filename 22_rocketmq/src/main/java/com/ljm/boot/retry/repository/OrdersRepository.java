package com.ljm.boot.retry.repository;


import com.ljm.boot.retry.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdersRepository extends JpaRepository<Orders,Long> {
}
