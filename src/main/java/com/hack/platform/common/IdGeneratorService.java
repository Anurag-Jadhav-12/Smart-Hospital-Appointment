package com.hack.platform.common;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IdGeneratorService {

  @PersistenceContext
  private EntityManager entityManager;

  @Transactional
  public String next(String name, String prefix, int pad) {
    // lock row (MySQL)
    Query select = entityManager.createNativeQuery(
        "SELECT next_val FROM id_sequences WHERE name = ? FOR UPDATE"
    );
    select.setParameter(1, name);

    Number current = (Number) select.getSingleResult();
    long nextVal = current.longValue();

    Query update = entityManager.createNativeQuery(
        "UPDATE id_sequences SET next_val = next_val + 1 WHERE name = ?"
    );
    update.setParameter(1, name);
    update.executeUpdate();

    return prefix + "-" + String.format("%0" + pad + "d", nextVal);
  }
}