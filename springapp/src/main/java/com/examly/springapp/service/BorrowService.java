package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Borrow;

public interface BorrowService {
    Borrow saveBorrow(Borrow borrow);
    List<Borrow> getBorrow();
    Borrow getborrowById(long borrowId);

}
