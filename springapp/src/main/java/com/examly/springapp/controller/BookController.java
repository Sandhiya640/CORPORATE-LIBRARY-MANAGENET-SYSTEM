package com.examly.springapp.controller;

import java.util.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Book;
import com.examly.springapp.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    BookService bookServ;

    @PostMapping
    public ResponseEntity<Book> saveBook(@RequestBody Book book){
        Book saved=bookServ.saveBook(book);
        if(saved!=null){
            return new ResponseEntity<Book>(saved,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(){
        List<Book> books=bookServ.getAllBooks();
        if(!books.isEmpty()){
            return new ResponseEntity<>(books,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<Book> getBookById(@PathVariable long bookId){
        Book found=bookServ.getBookById(bookId);
        if(found!=null){
            return new ResponseEntity<>(found,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{bookId}")
    public ResponseEntity<Book> editBook(@PathVariable long bookId,@RequestBody Book book){
        Book edited=bookServ.editBook(book, bookId);
        if(edited!=null){
            return new ResponseEntity<>(edited,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Book>> getBooksByCategoryName(
        @PathVariable String categoryName) {

        List<Book> books = bookServ.getBooksByCategoryName(categoryName);

        if (books.isEmpty()) {
         return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
            return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getBookByTitle(@PathVariable String title) {

    List<Book> books = bookServ.getBooksByTitle(title);

    if (books == null || books.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No book found with title: " + title);
    }

    return ResponseEntity.ok(books);
    }



}
