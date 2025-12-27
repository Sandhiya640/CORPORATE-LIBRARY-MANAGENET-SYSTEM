package com.examly.springapp.service;

import java.util.List;



import com.examly.springapp.model.Book;



public interface BookService {
    Book saveBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(long bookId);
    Book editBook(Book newDetail,long bookId);
    List<Book> getBooksByCategoryName(String categoryName);
    List<Book> getBooksByTitle(String title);

}
