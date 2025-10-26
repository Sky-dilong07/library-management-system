package com.example.librarymanagement.service;

import com.example.librarymanagement.model.BookModel;
import com.example.librarymanagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    public BookRepository bookrepository;

    //1. ADD METHOD
    public BookModel addMethod(String title, String author){
        BookModel bm = new BookModel();
        bm.setTitle(title);
        bm.setAuthor(author);
        bm.setAvailable(true);

        BookModel savedbook = bookrepository.save(bm);

        return savedbook;
    }

    //2. LIST ALL BOOKS
    public List<BookModel> listAllBooks(){
        return bookrepository.findAll();
    }

    // 3. UPDATE BOOK

    public Optional<BookModel> updateBook(int id, String title,String author){
        Optional<BookModel> bm = bookrepository.findById(id);

        if(bm.isPresent()){
            BookModel book = bm.get();
            book.setTitle(title);
            book.setAuthor(author);
            BookModel updatedBook = bookrepository.save(book);
            return Optional.of(updatedBook);
        } else {
        return Optional.empty();
    }
    }

    // 4. Borrowed Book
    public BookModel borrowedBook(int id){

    BookModel book = bookrepository.findById(id).orElse(null);
    if(book == null){
        System.out.println("Book Not Found");
        return null;
    }
    if(book.isBorrowed()){
        System.out.println("Book is not available");
        return null;
    }
    book.setBorrowed(true);
    BookModel updatedbook = bookrepository.save(book);
    System.out.println("Book borrowed Successfully");
    return updatedbook;
    }

    // 5. Return Book
    public BookModel returnBook(int id){
        Optional<BookModel> book = bookrepository.findById(id);
        if(!book.isPresent()){
            System.out.println("Book Not Found");
            return null;
        }

        BookModel books = book.get();
        if(!books.isBorrowed()){
            System.out.println("Book is Available");
            return null;
        }
        books.setBorrowed(false);
        BookModel updatedBook = bookrepository.save(books);

        System.out.println("Book returned successfully");
        return updatedBook;
    }

    // 6. Delete Book
    public BookModel deleteBook(int id) {
        Optional<BookModel> bookOpt = bookrepository.findById(id);
        if (!bookOpt.isPresent()) {
            System.out.println("Book not found");
            return null;
        }
        BookModel bookToDelete = bookOpt.get();
        bookrepository.delete(bookToDelete);
        System.out.println("Book deleted successfully");
        return bookToDelete;
    }
}
