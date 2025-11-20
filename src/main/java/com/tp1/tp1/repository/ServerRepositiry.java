package com.tp1.tp1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tp1.tp1.model.Server;

public interface ServerRepositiry extends JpaRepository <Server,Long>{

    Optional<Server> findByIpAddress(String ipAddress);
}