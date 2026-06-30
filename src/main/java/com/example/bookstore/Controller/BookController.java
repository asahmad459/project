package com.example.bookstore.Controller;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.bookstore.Services.BookService;
import com.example.bookstore.Services.MyBookListService;
import com.example.bookstore.entity.Book;
import com.example.bookstore.entity.MyBookList;



@Controller
public class BookController {
     
    private final BookService service;
    private final MyBookListService myBookService;

    public BookController(BookService service, MyBookListService myBookService) {
        this.service = service;
        this.myBookService = myBookService;
    }

    @GetMapping("/index")
    public String home() {
        return "index";
    }

     //when we open the register tab then its open the bookregister page
    @GetMapping("/book_register")
    public String bookregister() {
        return "bookregister";
    }

    //اینجا  تمام کتاب ها را نشان دادیم از دیتابس
   @GetMapping("/available_books")
   public ModelAndView getAllBook() {
        List<Book> list = service.getAllBooks();

        ModelAndView m = new ModelAndView();
        m.setViewName("bookList");
        m.addObject("books", list);

        return new ModelAndView("booklist", "book", list);
}
    //اینجا  تمام یک کتاب نو اظافه میکینیم 
    @PostMapping("/save")
    public String addBook(@ModelAttribute Book b) {
       service.saveBook(b);
        
        return "redirect:/available_books";
    }
    // Get all books
    @GetMapping("/all")
    public List<Book> getAllBooks() {
        return service.getAllBooks();
        
    }
   //Get mybook data
   @GetMapping("/my_Books")
   public String getMyBooks(Model model) {

       List<MyBookList>List=myBookService.getAllMyBooks();
       model.addAttribute("book", List);
       return "myBooks";
   }
   
   //when claick on buton add my book the mention book save to DB and added


@RequestMapping("/mylist/{id}")
public String getMyList(@PathVariable("id") int id) {
    Book b = service.getBookById(id);

MyBookList mb = new MyBookList();
mb.setName(b.getName());
mb.setAuthor(b.getAuthor());
mb.setPrice(b.getPrice());

    myBookService.saveMyBooks(mb);

    return "redirect:/my_Books";
}

@RequestMapping("/editBook/{id}")
public String editBook(@PathVariable("id") int id, Model model) {
    Book b = service.getBookById(id);
    model.addAttribute("book", b);
    return "bookEdit";


}
@RequestMapping("/deleteBook/{id}")
public String deleteBook(@PathVariable("id") int id) {
    service.deleteById(id);
    return "redirect:/available_books";
}




}
