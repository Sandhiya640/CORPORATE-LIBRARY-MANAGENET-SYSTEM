package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService  {
    @Autowired
    BookRepo bookRepo;

    public Book saveBook(Book book){
        return bookRepo.save(book);
    }

    public List<Book> getAllBooks(){
        return bookRepo.findAll();
    }

    public Book getBookById(long bookId){
        return bookRepo.findById(bookId).orElse(null);
    }
    
    public Book editBook(Book newDetail,long bookId){
     if (!bookRepo.existsById(bookId)) {
        return null;
     }
     Book existingDetail=bookRepo.findById(bookId).orElse(null);
     if(existingDetail!=null){
        existingDetail.setAuthor(newDetail.getAuthor());
        existingDetail.setAvailable(newDetail.getAvailable());
        existingDetail.setTitle(newDetail.getTitle());
        existingDetail.setBookCategory(newDetail.getBookCategory());
        return bookRepo.save(existingDetail);
     }
     else{
        return null;
     }
    }
    @Override
    public List<Book> getBooksByCategoryName(String categoryName) {
     return bookRepo.findByBookCategory_CategoryName(categoryName);
    }

    @Override
    public List<Book> getBooksByTitle(String title) {
        return bookRepo.findByTitle(title);
    }

    

}
