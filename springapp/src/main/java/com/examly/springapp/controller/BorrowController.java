package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.service.BorrowService;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {
    @Autowired
    BorrowService borrowServ;

    @PostMapping
    public ResponseEntity<Borrow> saveBorrow(Borrow borrow){
        Borrow added=borrowServ.saveBorrow(borrow);
        if(added!=null){
            return new ResponseEntity<>(added,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public ResponseEntity<List<Borrow>> getBorrow(){
     List<Borrow> found=borrowServ.getBorrow();
     if(found.size()>0){
        return new ResponseEntity<>(found,HttpStatus.OK);
     }
     return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @GetMapping("/{borrowId}")
    public ResponseEntity<Borrow> getborrowById(@PathVariable long borrowId){
        Borrow find=borrowServ.getborrowById(borrowId);
        if(find!=null){
            return new ResponseEntity<>(find,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
