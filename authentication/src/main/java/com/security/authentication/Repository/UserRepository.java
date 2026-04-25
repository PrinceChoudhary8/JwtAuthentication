package com.security.authentication.Repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.security.authentication.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

  
    Optional<UserEntity> findByEmail(String email);

  
} 
