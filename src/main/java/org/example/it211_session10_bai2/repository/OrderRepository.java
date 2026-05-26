package org.example.it211_session10_bai2.repository;

import org.example.it211_session10_bai2.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}
