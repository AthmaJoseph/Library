package com.books.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "Title is required")
	private String title;
	
	@NotBlank(message = "Author is required")
	private String author;
	
	@Min(value=1500,message = "Invalid year add above 1500")
	private int publicationYear;
	
	@NotBlank(message = "ISBN is required")
	@Size(min=5, max=10,message="ISBN must be 5-10 characters")
	private String isbn;
	
	@NotBlank(message="Number is required")
	@Pattern(
//			? - the character can be seen 0 or 1 time
			regexp = "^(\\+91)?[6-9][0-9]{9}$",
			message = "Please enter a valid Indian phone number"
			)
	private String phone;
	private String email;
	@NotBlank(message="Email is required")
	@Email
	
	
	public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
	private String fileName;	
	@Lob
	private byte[] img;
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public byte[] getImg() {
		return img;
	}
	public void setImg(byte[] img) {
		this.img = img;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public int getPublicationYear() {
		return publicationYear;
	}
	public void setPublicationYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
}
