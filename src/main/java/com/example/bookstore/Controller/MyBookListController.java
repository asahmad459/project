package com.example.bookstore.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.bookstore.Services.MyBookListService;


@Controller
public class MyBookListController {

      

private MyBookListService service;


public MyBookListController(MyBookListService service) {
        this.service = service;

}



@RequestMapping("/deleteMyList/{id}")
public String deleteMyList(@PathVariable("id") int id) {
    service.deleteById(id);
    return "redirect:/my_Books";
}




}
