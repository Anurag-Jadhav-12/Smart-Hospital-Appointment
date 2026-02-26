package com.hack.platform.team;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "counters")
public class Counter {

  @Id
  private String name;

  @Column(nullable = false)
  private Long seq;

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public Long getSeq() { return seq; }
  public void setSeq(Long seq) { this.seq = seq; }
}