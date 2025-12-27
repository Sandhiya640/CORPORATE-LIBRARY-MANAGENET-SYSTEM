package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;

@Service
public class BorrowServiceImpl implements BorrowService{
    @Autowired
    BorrowRepo borrowRepo;

    public Borrow saveBorrow(Borrow borrow){
      return borrowRepo.save(borrow);
    }

    public List<Borrow> getBorrow(){
        return borrowRepo.findAll();
    }

    public Borrow getborrowById(long borrowId){
        return borrowRepo.findById(borrowId).orElse(null);
    }
}
