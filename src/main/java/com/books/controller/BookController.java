package com.books.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.books.model.Book;
import com.books.service.BookService;

import jakarta.validation.Valid;

@Controller
public class BookController {

    @Autowired
    private BookService service;

    // Home page
    @GetMapping("/")
    public String indexPage() {
        return "index";
    }

    // List all books
    @GetMapping("/list")
    public String listBooks(Model model) {
        List<Book> books = service.getAllBooks();
        model.addAttribute("books", books);
        return "book_list";
    }

    // Show Add Book form
    @GetMapping("/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "book_form";
    }

    // Save new book
    @PostMapping("/save")
    public String addBook(@Valid @ModelAttribute Book book,BindingResult result,
                          Model model,
                          @RequestParam(value="imageFile") MultipartFile file) {
    	
    		//handle bean validation errors
    	if(result.hasErrors()) {
    		model.addAttribute("book",book);
    		return "book_form";
    	}
    	
    	//file validation
    	if(file==null || file.isEmpty()) {
    		model.addAttribute("failed","Please upload an image");
    		model.addAttribute("book",book);
    		return "book_form";
    	}
    	
    	//3 Safely read file
    	

        try {
            book.setFileName(file.getOriginalFilename());
            book.setImg(file.getBytes());

            boolean check = service.createBook(book);

            if (check) {
                model.addAttribute("success", "Book saved successfully!");
            } else {
                model.addAttribute("failed", "Failed to save book.");
            }

        } catch (IOException e) {
            model.addAttribute("failed", "Error uploading image: " + e.getMessage());
        }

        return "book_form";
    }

    // Delete book
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
        return "redirect:/list";
    }

    // Show update form
    @GetMapping("/update/{id}")
    public String updateForm(@PathVariable Long id, Model model) {
        Book book = service.getBookBYId(id);
        model.addAttribute("book", book);
        return "update_book";
    }

    // Update book
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book) {
        book.setId(id);
        service.updateBook(id, book);
        return "redirect:/list";
    }
}
