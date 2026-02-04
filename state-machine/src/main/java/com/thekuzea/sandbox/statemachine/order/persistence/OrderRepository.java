package com.thekuzea.sandbox.statemachine.order.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thekuzea.sandbox.statemachine.order.persistence.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {

}
