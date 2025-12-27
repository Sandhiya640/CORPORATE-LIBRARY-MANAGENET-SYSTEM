package com.examly.springapp.service;
import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.BookCategory;

public interface BookCategoryService {
    BookCategory saveCategory(BookCategory category);
    List<BookCategory> getCategory();
    BookCategory getCategoryById(long categoryId);
    BookCategory editBookCategory(long categoryId,BookCategory newDetail);
    boolean deleteCategory(long categoryId);
    List<BookCategory> sortBookCategoriesByField(String field);
    Page<BookCategory> bookCatOffsetPagesize(int offset,int pagesize);
    Page<BookCategory> bookCatOffsetPageSort(int offset,int pagesize,String field);
    
}



