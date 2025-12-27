package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService service;

  
    @PostMapping
    public ResponseEntity<BookCategory> addBookCategory(
            @RequestBody(required = false) BookCategory category) {

        if (category == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(service.addBookCategory(category), HttpStatus.CREATED);
    }

    
    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllBookCategories() {
        List<BookCategory> list = service.getAllBookCategories();
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<?> getBookCategoryById(@PathVariable("id") Long id) {
        BookCategory category = service.getBookCategoryById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book category not found with id: " + id);
        }
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updateBookCategory(
            @PathVariable Long id,
            @RequestBody BookCategory category) {

        BookCategory existing = service.getBookCategoryById(id);
        if (existing == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(service.updateBookCategory(id, category), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookCategory(@PathVariable Long id) {
        BookCategory existing = service.getBookCategoryById(id);
        if (existing == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        service.deleteBookCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/page/{page}/{size}")
    public Page<BookCategory> getBookCategoriesByPage(
            @PathVariable int page,
            @PathVariable int size) {

        Pageable pageable = PageRequest.of(page, size);
        return service.getBookCategoriesWithPagination(pageable);
    }
}
