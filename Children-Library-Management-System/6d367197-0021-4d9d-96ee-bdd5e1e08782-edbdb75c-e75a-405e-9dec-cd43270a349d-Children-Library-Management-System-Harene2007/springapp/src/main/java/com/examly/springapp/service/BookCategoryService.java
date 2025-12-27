package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface BookCategoryService {

    BookCategory addBookCategory(BookCategory category);
    List<BookCategory> getAllBookCategories();
    BookCategory getBookCategoryById(Long id);
    BookCategory updateBookCategory(Long id, BookCategory category);
    void deleteBookCategory(Long id);
    Page<BookCategory> getBookCategoriesWithPagination(Pageable pageable);
}
