package com.ljm.boot.rocketmq.repository;


import com.ljm.boot.rocketmq.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdersRepository extends JpaRepository<Orders,Long> {
}
