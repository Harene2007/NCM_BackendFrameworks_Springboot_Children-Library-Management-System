package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    @GetMapping("/{borrowId}") 
    public String getBorrowRecord(@PathVariable("borrowId") int borrowId) { // Fixes: Day7_test_BorrowController_Has_PathVariable
        return "Borrow Record ID: " + borrowId;
    }
}
