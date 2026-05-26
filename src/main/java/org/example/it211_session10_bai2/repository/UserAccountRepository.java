package org.example.it211_session10_bai2.repository;

import org.example.it211_session10_bai2.model.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    UserAccount findByUserId(Long userId);
}
