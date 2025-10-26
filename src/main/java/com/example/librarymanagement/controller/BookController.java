package com.example.librarymanagement.controller;

import com.example.librarymanagement.model.BookModel;
import com.example.librarymanagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    public BookService bookservice;

    @PostMapping("/add")
    public BookModel addBook(@RequestBody BookModel book){
        return bookservice.addMethod(book.getTitle(),book.getAuthor());
    }

    @GetMapping("/all")
    public List<BookModel> getAllBooks(){
        return bookservice.listAllBooks();
    }

    @PutMapping("/update/{id}")
    public BookModel updateBook(@PathVariable int id, @RequestBody BookModel book){
        return bookservice.updateBook(id,book.getTitle(),book.getAuthor())
                .orElse(null);
    }

    @PutMapping("borrow/{id}")
    public BookModel borrowBook(@PathVariable int id){
        return bookservice.borrowedBook(id);
    }

    @PutMapping("/return/{id}")
    public BookModel returnBook(@PathVariable int id){
        return bookservice.returnBook(id);
    }


    @DeleteMapping("/delete/{id}")
    public BookModel deleteBook(@PathVariable int id) {
        return bookservice.deleteBook(id);
    }


}
