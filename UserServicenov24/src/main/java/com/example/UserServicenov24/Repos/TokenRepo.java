package com.example.UserServicenov24.Repos;


import com.example.UserServicenov24.Models.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TokenRepo extends JpaRepository<Token,Long> {

    Optional<Token> findByValueAndDeletedAndExpiryAtGreaterThan(
            String token,boolean isDeleted,long expiryTime);
}
