package com.booksmanage.bookApplication.repository;

import com.booksmanage.bookApplication.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
}
