package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
@Service
public class BookCategoryServiceImpl implements BookCategoryService{
    @Autowired
    BookCategoryRepo bookCatRepo;
    
    @Override
    public BookCategory saveCategory(BookCategory category){
        return bookCatRepo.save(category);
    }
    
    @Override
    public List<BookCategory> getCategory(){
        return bookCatRepo.findAll();
    }

    @Override
    public BookCategory getCategoryById(long categoryId){
        return bookCatRepo.findById(categoryId).orElse(null);
    }
    

    @Override
    public BookCategory editBookCategory(long categoryId,BookCategory newDetail){
        if(!bookCatRepo.existsById(categoryId)){
            return null;
        }
        BookCategory existingDetail=bookCatRepo.findById(categoryId).orElse(null);
        if(existingDetail!=null){
            existingDetail.setCategoryName(newDetail.getCategoryName());
            return bookCatRepo.save(existingDetail);
        }
        else{
            return null;
        }
    }

    @Override
    public boolean deleteCategory(long categoryId){
        if(!bookCatRepo.existsById(categoryId)){
            return false;
        }
        bookCatRepo.deleteById(categoryId);
        return true;
    }


    @Override
    public List<BookCategory> sortBookCategoriesByField(String field){
        Sort sort=Sort.by(field);
        return bookCatRepo.findAll(sort);
    }

    @Override
    public Page<BookCategory> bookCatOffsetPagesize(int offset,int pagesize){
        Pageable pageable=PageRequest.of(offset, pagesize);
        return bookCatRepo.findAll(pageable);
    }

    @Override
    public Page<BookCategory> bookCatOffsetPageSort(int offset,int pagesize,String field){
        Pageable pageable=PageRequest.of(offset, pagesize,Sort.by(field));
        return bookCatRepo.findAll(pageable);

    }

}
