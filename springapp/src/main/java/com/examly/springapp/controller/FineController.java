package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Fine;
import com.examly.springapp.service.FineService;

@RestController
@RequestMapping("/api/fines")
public class FineController {
    @Autowired
    FineService fineServ;

    @PostMapping
    public ResponseEntity<Fine> addFine(@RequestBody Fine fine){
        Fine saved=fineServ.addFine(fine);
        if (saved!=null) {
            return new ResponseEntity<>(saved,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public ResponseEntity<List<Fine>> getAllFine(){
        List<Fine> fines=fineServ.getAllFine();
        if(fines.size()>0){
            return new ResponseEntity<List<Fine>>(fines,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping("/{fineId}")
    public ResponseEntity<Fine> getFineById(@PathVariable long fineId){
        Fine found=fineServ.getFineById(fineId);
        if(found!=null){
            return new ResponseEntity<>(found,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
}
