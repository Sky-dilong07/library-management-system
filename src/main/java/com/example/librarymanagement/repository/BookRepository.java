package com.example.librarymanagement.repository;

import com.example.librarymanagement.model.BookModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookModel,Integer> {

}
