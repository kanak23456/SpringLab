package com.jlcindia.springboot;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BooksController {
	
	@GetMapping(value = "/showBooks")
	public String getBooks(HttpSession session) {
		System.out.println("BooksController-getBooks()");
		
		List<Book> blist=new ArrayList<>();
		
		Book mybook1=new Book(101, "Master SpringBoot", "Kanak Lata", 1000.0, "JLC");
		Book mybook2=new Book(102, "Master MicroServices", "Kanak Lata", 1000.0, "JLC");
		Book mybook3=new Book(103, "Master Angular", "Kanak Lata", 1000.0, "JLC");
		Book mybook4=new Book(104, "Master React", "Kanak Lata", 1000.0, "JLC");
		Book mybook5=new Book(105, "Master Java Full Stack", "Kanak Lata", 1000.0, "JLC");
                Book mybook6=new Book(106, "Master Java Full Stack2", "Kanak Lata", 3000.0, "JLC");

		blist.add(mybook1);
		blist.add(mybook2);
		blist.add(mybook3);
		blist.add(mybook4);
		blist.add(mybook5);
                blist.add(mybook6);
		
		session.setAttribute("MyBooks", blist);
		return "booksList";
	}

}
