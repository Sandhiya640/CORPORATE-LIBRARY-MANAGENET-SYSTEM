//borrow.java
package com.examly.springapp.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Borrow {
    @Id
    private long borrowId;

    private Date borrowDate;
    private Date returnDate;
    public long getBorrowId() {
        return borrowId;
    }
    public void setBorrowId(long borrowId) {
        this.borrowId = borrowId;
    }
    
    public Date getBorrowDate() {
        return borrowDate;
    }
    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }
    public Date getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
    public Borrow() {
    }
    public Borrow(long borrowId,  Date borrowDate, Date returnDate) {
        this.borrowId = borrowId;
       
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }
    

    
}
