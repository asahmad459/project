package com.example.bookstore.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bookstore.Repository.MyBookRepository;
import com.example.bookstore.entity.MyBookList;

@Service
public class MyBookListService {

     
private final MyBookRepository mybook;

public MyBookListService(MyBookRepository myBook) {
    this.mybook = myBook;
}


    public void saveMyBooks(MyBookList book) {
    mybook.save(book);

    }

    //show my books in my books page 
  public List<MyBookList> getAllMyBooks(){
    return mybook.findAll();
  }
    
//delete books from my books page
public void deleteById(int id){
    mybook.deleteById(id);
}




  }
