package com.springboot.dao;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.springboot.entity.Book;
import com.springboot.repository.BookRepository;

@Repository
public class BookDao {
	
	@Autowired
	private BookRepository bookRepository;
	
	public Book saveBook(Book book) {
		return bookRepository.save(book);
	}
	
	public List<Book> saveAllBooks(List<Book> books){
		return bookRepository.saveAll(books);
	}
	
	public List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	public Optional<Book> getBookById(Integer id) {
		return bookRepository.findById(id);
	}
	
	public void deleteBook(Book book) {
		bookRepository.delete(book);
	}
	
	public void deleteAllBook() {
		bookRepository.deleteAll();
	}
	
	public List<Book> getBookByAuthor(String author) {
		return bookRepository.findByAuthor(author);
	}
	
	public Optional<Book> getBookByAuthorAndTitle(String author,String title) {
		return bookRepository.findByAuthorAndTitle(author,title);
	}
	
	public List<Book> getBookByPriceGreaterThan(Double price){
		return bookRepository.findByPriceGreaterThan(price);
	}
	
	//Find Book by availability
	public List<Book> getBookByAvailability(){
		return bookRepository.getBookByAvailability();
	}
	
	//Find Book by Genre
	public List<Book> getBookByGenre(String genre){
		return bookRepository.getBookByGenre(genre);
	}
	
	//Find Book based on PublishedYear
	public List<Book> getBookByPublishedYear(Integer year){
		return bookRepository.getBookByPublishedYear(year);
	}
	
	//Pagination
	public Page<Book> getBookByPagination(Integer pageNumber,Integer pageSize){
		return bookRepository.findAll(PageRequest.of(pageNumber, pageSize));
	}
	
	//Sorting
	public List<Book> getBookBySorting(String field){
		return bookRepository.findAll(Sort.by(field).ascending());
	}
	
	public Page<Book> getBookByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field){
		return bookRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
	}
}
