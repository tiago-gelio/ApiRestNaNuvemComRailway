package com.Spring.ApiRestNaNuvemComRailway.domain.repository;

import com.Spring.ApiRestNaNuvemComRailway.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

  boolean existsByAccountNumber(String accountNumber);
}
