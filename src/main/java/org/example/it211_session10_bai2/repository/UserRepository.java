package org.example.it211_session10_bai2.repository;

import org.example.it211_session10_bai2.model.entity.Order;
import org.example.it211_session10_bai2.model.entity.User;
import org.example.it211_session10_bai2.model.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}

