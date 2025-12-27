package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;

@Service
public class FineServiceImpl implements FineService {
    @Autowired
    FineRepo fineRepo;

    public Fine addFine(Fine fine){
        return fineRepo.save(fine);
    }

    public List<Fine> getAllFine(){
        return fineRepo.findAll();
    }

    public Fine getFineById(long fineId){
        return fineRepo.findById(fineId).orElse(null);
    }

}
