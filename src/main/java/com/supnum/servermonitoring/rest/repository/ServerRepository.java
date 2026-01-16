package com.supnum.servermonitoring.rest.repository;

import com.supnum.servermonitoring.rest.model.Server;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
    Server findByName(String name);
}