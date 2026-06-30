package com.example.bookstore.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookstore.entity.Book;



public interface BookRepository extends JpaRepository<Book,Integer>{



}
