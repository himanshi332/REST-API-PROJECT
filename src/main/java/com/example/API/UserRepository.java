package com.example.API;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
Optional<User> findByUsernameAndPassword(String Username , String password);

    
}

   
    

