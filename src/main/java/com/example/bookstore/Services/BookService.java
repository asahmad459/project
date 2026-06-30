package com.example.bookstore.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bookstore.Repository.BookRepository;
import com.example.bookstore.entity.Book;



@Service
public class BookService {
      
      //conect serivece class to repositry its used once on page
       private final BookRepository bRepo;

     public BookService(BookRepository bRepo) {
        this.bRepo = bRepo;
    }
    //til here 


   //here we start the save book into DB
    public void saveBook(Book book) {
        bRepo.save(book);
    }


    //اینجا  تمام کتاب ها را نشان دادیم از دیتابس
   public List<Book> getAllBooks(){
      return bRepo.findAll();


   }

   //when click on button its shows specific book by id
    public Book getBookById(int id) {
    return bRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
}

public void deleteById(int id){
    bRepo.deleteById(id);
}


}
