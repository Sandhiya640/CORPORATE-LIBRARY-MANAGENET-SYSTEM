package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;


@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {
   @Autowired
   BookCategoryService bookCatServ;

    @PostMapping
    public ResponseEntity<BookCategory> saveCategory(@RequestBody BookCategory bookCat){
       BookCategory saved=bookCatServ.saveCategory(bookCat);
       if(saved!=null){
         return new ResponseEntity<BookCategory>(saved,HttpStatus.CREATED);
       }
       return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
       }
    @GetMapping
    public ResponseEntity<List<BookCategory>> getCategory(){
        List<BookCategory> categories=bookCatServ.getCategory();
        if(categories.size()>0){
         return new ResponseEntity<>(categories,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/{categoryId}")
   public ResponseEntity<?> getCategoryById(@PathVariable long categoryId) {

    BookCategory category = bookCatServ.getCategoryById(categoryId);

    if (category == null) {
        return new ResponseEntity<>(
            "Book category not found",
            HttpStatus.NOT_FOUND
        );
    }

    return new ResponseEntity<>(category, HttpStatus.OK);
}



    @PutMapping("/{categoryId}")
    public ResponseEntity<BookCategory> editBookCategory(@PathVariable long categoryId,@RequestBody BookCategory bookCat){
       BookCategory edited=bookCatServ.editBookCategory(categoryId, bookCat);
       if (edited!=null) {
        return new ResponseEntity<>(edited,HttpStatus.OK);
       }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    @DeleteMapping("/{categoryId}")
    public boolean deleteCategory(@PathVariable long categoryId){
       Boolean deleted=bookCatServ.deleteCategory(categoryId);
       if (deleted!=false) {
        return true;
       }
       return false;
    }
   

    @GetMapping("/page/{offset}/{pagesize}")
    public ResponseEntity<Page<BookCategory>> bookCatOffsetPageSize(@PathVariable int offset,@PathVariable int pagesize){
        Page<BookCategory> bookcategory=bookCatServ.bookCatOffsetPagesize(offset, pagesize);
       
        return new ResponseEntity<>(bookcategory,HttpStatus.OK);
    }

}
