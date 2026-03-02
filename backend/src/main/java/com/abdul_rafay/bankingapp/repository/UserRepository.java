package com.abdul_rafay.bankingapp.repository;

import com.abdul_rafay.bankingapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCnic(String cnic);

    boolean existsByCnic(String cnic);
}
