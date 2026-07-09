package com.springboot.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.springboot.dto.ResponseStructure;
import com.springboot.entity.Book;
import com.springboot.exception.IdNotFoundException;
import com.springboot.exception.NoRecordAvailableException;
import com.springboot.repository.BookRepository;
import com.springboot.service.BookService;

@RestController
@RequestMapping("/book")
public class BookController {
	
	
	@Autowired
	private BookRepository bookRepository;
	
	@Autowired
	private BookService bookService;
	
	//Insert a record
	//method --> T save(T ref)
	@PostMapping
	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
		return bookService.saveBook(book);
	}
	
	//Insert multiple records
	//method --> List<T> saveAll(List<T> ref)
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Book>>> saveAllBooks(@RequestBody List<Book> books) {
		return bookService.saveAllBooks(books);
	}
	
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
		return bookService.getAllBooks();
	}
	
	
	//Fetch by id
	//method --> Optional<T> findById(id)
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable Integer id) {
		return bookService.getBookById(id);
	}	
	
	
	//Update the record
	//method --> T save(T ref)
	@PutMapping
	public ResponseEntity<ResponseStructure<Book>> updateBook(@RequestBody Book book) {
		return bookService.updateBook(book);		
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable Integer id) {
		return bookService.deleteBook(id);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deleteAllBook() {
		return bookService.deleteAllBook();
	}
	
	
	//
	@GetMapping("/author/{author}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(@PathVariable String author)
	{
		return bookService.getBookByAuthor(author);
	}
	
	//fetch 
	@GetMapping("/author/{author}/{title}")
	public ResponseEntity<ResponseStructure<Book>> getBookByAuthorAndTitle(@PathVariable String author,@PathVariable String title)
	{
		return bookService.getBookByAuthorAndTitle(author, title);
	}
	
	@GetMapping("/price/{price}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByPriceGreaterThan(@PathVariable Double price)
	{
		List<Book> books = bookRepository.findByPriceGreaterThan(price);
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
		
		if(!books.isEmpty())
		{
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Book records for Price:"+price+" is retrieved.");
			response.setData(books);
			
			return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("The Book records for price:"+price+" is not available in DB.");
		}	
	}
	
	//Find Book by Availability
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAvailability(){
		return bookService.getBookByAvailability();
	}
	
	//Find Book By Genre
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByGenre(@PathVariable String genre){
		return bookService.getBookByGenre(genre);
	}
	
	//Find Book By Published Year
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByPublishedYear(@PathVariable Integer publishedYear){
		return bookService.getBookByPublishedYear(publishedYear);
	}
	
	
	@GetMapping("/page/{pageNumber}/{pageSize}")
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(@PathVariable Integer pageNumber,@PathVariable Integer pageSize){
		return bookService.getBookByPagination(pageNumber, pageSize);
	}
	
	@GetMapping("/sort/{field}")
	public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(@PathVariable String field){
		return bookService.getBookBySorting(field);
	}
	
	@GetMapping("/page/sort/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field){
		return bookService.getBookByPaginationAndSorting(pageNumber, pageSize,field);
	}
}

