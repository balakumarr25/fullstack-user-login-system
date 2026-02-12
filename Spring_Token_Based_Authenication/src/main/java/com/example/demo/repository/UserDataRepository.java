package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.demo.enitity.userdata;

@Repository
public interface UserDataRepository extends JpaRepository<userdata, Integer> {

    @Query("SELECT u FROM userdata u WHERE u.username = ?1")
    userdata findByUsername(String username);
}
