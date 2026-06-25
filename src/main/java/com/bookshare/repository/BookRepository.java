package com.bookshare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookshare.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}