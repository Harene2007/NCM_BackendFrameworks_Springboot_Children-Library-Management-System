package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.*;
import com.examly.springapp.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo repository;

    @Override
    public BookCategory addBookCategory(BookCategory category) {
        return repository.save(category);
    }

    @Override
    public List<BookCategory> getAllBookCategories() {
        return repository.findAll();
    }

    @Override
    public BookCategory getBookCategoryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public BookCategory updateBookCategory(Long id, BookCategory category) {
        BookCategory existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setCategoryName(category.getCategoryName());
            return repository.save(existing);
        }
        return null;
    }
    @Override
public void deleteBookCategory(Long id) {
    repository.deleteById(id);
}
@Override
    public Page<BookCategory> getBookCategoriesWithPagination(Pageable pageable) {
        return repository.findAll(pageable);

}
}
