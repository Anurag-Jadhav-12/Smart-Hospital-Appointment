package com.hack.platform.team;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface CounterRepository extends JpaRepository<Counter, String> {

  @Modifying
  @Query(value = "UPDATE counters SET seq = LAST_INSERT_ID(seq + 1) WHERE name = ?1", nativeQuery = true)
  int increment(String name);

  @Query(value = "SELECT LAST_INSERT_ID()", nativeQuery = true)
  Long lastInsertId();
}