package com.example.demo.repository;

import com.example.demo.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository // marks the bean as being responsible for database access
public interface UserRepository extends JpaRepository<Users, Long>{
    boolean existsByUsername(String username);
    Optional<Users> findByUsername(String username);
    //this repo manages entity User, the ID is of type Long
}
