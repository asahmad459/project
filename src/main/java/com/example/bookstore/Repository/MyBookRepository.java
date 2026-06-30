package com.example.bookstore.Repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.bookstore.entity.MyBookList;


public interface MyBookRepository extends JpaRepository<MyBookList, Integer>{
  
}
