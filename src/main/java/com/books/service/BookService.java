package com.books.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.books.model.Book;
import com.books.repository.BookRepository;

@Service
public class BookService {
@Autowired BookRepository repo;

public Boolean  createBook(Book book) {
	try {
	repo.save(book);
	return true;
	}
	catch(Exception e) {
		return false;
	}
	
	
}

public List<Book> getAllBooks() {
	
	return repo.findAll();
}


public void deleteBook(Long id) {
	repo.deleteById(id);

}

public Book getBookBYId(Long id) {
	// TODO Auto-generated method stub
	return repo.findById(id).orElse(null);
}

public Book updateBook(Long id, Book updatedBook) {
	if(repo.existsById(id)) {
		updatedBook.setId(id);
		return repo.save(updatedBook);
	}
	return null;
	
}
	
}
