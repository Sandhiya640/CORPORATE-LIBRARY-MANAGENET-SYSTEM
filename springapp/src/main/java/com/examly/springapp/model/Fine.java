//Fine.java
package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Fine {
  @Id
  private long fineId;
  private double amount;
 
  public long getFineId() {
    return fineId;
  }
  public void setFineId(long fineId) {
    this.fineId = fineId;
  }
  public double getAmount() {
    return amount;
  }
  public void setAmount(double amount) {
    this.amount = amount;
  }

  public Fine() {
  }
  public Fine(long fineId, double amount) {
    this.fineId = fineId;
    this.amount = amount;
  }
    
}