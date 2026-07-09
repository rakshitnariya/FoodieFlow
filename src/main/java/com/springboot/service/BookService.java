package com.springboot.service;


import java.security.interfaces.RSAKey;
import java.util.List;
import java.util.Optional;

import org.hibernate.boot.model.source.internal.hbm.RootEntitySourceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.springboot.dao.BookDao;
import com.springboot.dto.ResponseStructure;
import com.springboot.entity.Book;
import com.springboot.exception.IdNotFoundException;
import com.springboot.exception.NoRecordAvailableException;

@Service
public class BookService {
	
	@Autowired
	private BookDao bookDao;
	
	public ResponseEntity<ResponseStructure<Book>> saveBook(Book book){
		ResponseStructure<Book> response=new ResponseStructure<Book>();
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("The Book has been saved");
		response.setData(bookDao.saveBook(book));
		//ResponseEntity + ResponseStructure
		return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.CREATED);
		
		//or use this only ResponseEntity
		//return new ResponseEntity<Book>(bookRepository.save(book),HttpStatus.CREATED);
	}
	
	
	public ResponseEntity<ResponseStructure<List<Book>>> saveAllBooks(List<Book> books){
		ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("All the books have been saved");
		response.setData(bookDao.saveAllBooks(books));
		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks(){
		List<Book> books = bookDao.getAllBooks();
		if(!(books.isEmpty()))
		{
			ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All Books have been fecthed");
			response.setData(books);
			return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.CREATED);
		}
		else 
		{
			throw new NoRecordAvailableException("No Book Data in the Database");
		}
	}
	
	public ResponseEntity<ResponseStructure<Book>> getBookById(Integer id){
		ResponseStructure<Book> response=new ResponseStructure<Book>();
		Optional<Book> opt=bookDao.getBookById(id);
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("The Book with "+id+"has been fetched succesfully");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
		}
		//else {
			//response.setStatusCode(HttpStatus.NOT_FOUND.value());
			//response.setMessage("The Book with "+id+"has not found in the Data Base");
			//response.setData(opt.get());
			//return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.NOT_FOUND);
		//}
		else {
			throw new IdNotFoundException("The Book with "+id+" has not found in the Data Base");
		}	
	}
	
	public ResponseEntity<ResponseStructure<Book>> updateBook(Book book){
		ResponseStructure<Book> response=new ResponseStructure<Book>();
//		if(book.getId()==null) {
//			response.setStatusCode(HttpStatus.NO_CONTENT.value());
//			response.setMessage("Id has to be passed to update the book record");
//			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.NO_CONTENT);
//		}
		if(book.getId() == null) 
		{
			throw new IdNotFoundException("Id has to be passed to update the book record");
		}
		Optional<Book> opt=bookDao.getBookById(book.getId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("updated the record in the data base");
			response.setData(bookDao.saveBook(book));
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
		}
//		else {
//			response.setStatusCode(HttpStatus.NOT_FOUND.value());
//			response.setMessage("Id doesnt exist in the Data Base");
//			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.OK);
//		}
		else {
			throw new IdNotFoundException("Id doesnt exist in the Data Base");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteBook(Integer id){
		ResponseStructure<String> response=new ResponseStructure<String>();
		Optional<Book> opt=bookDao.getBookById(id);
		
		if(opt.isPresent()) {
			bookDao.deleteBook(opt.get());
//			response.setStatusCode(200); instead of hardcoding the statuscode we use HttpStatus...
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Deleted the record in the data base with id:"+id);
			response.setData("Deleted");
			
			
		}
//		else {
//			response.setStatusCode(HttpStatus.NOT_FOUND.value());
//			response.setMessage("cant Delete the record in the data base with id:"+id);
//			response.setData(null);
//			
//		}
		else {
			throw new IdNotFoundException("Id doesnt exist in the Data Base");
		}
		return new ResponseEntity<ResponseStructure<String>> (response,HttpStatus.OK);
	}
	
	
	public ResponseEntity<ResponseStructure<String>> deleteAllBook(){
		ResponseStructure<String> response=new ResponseStructure<String>();
		List<Book> books = bookDao.getAllBooks();
		
		if(!books.isEmpty()) {
			bookDao.deleteAllBook();
	//		response.setStatusCode(200); instead of hardcoding the statuscode we use HttpStatus...
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Deleted All the record in the DataBase");
			response.setData("Deleted All Records");
		}
		else {
			throw new NoRecordAvailableException("The Book records are not available");
		}
		return new ResponseEntity<ResponseStructure<String>> (response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAuthor(String author){
		List<Book> books = bookDao.getBookByAuthor(author);
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
		
		if(!books.isEmpty())
		{
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Book records for author:"+author+" is retrieved.");
			response.setData(books);
			
			return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("The Book records for author:"+author+" is not available in DB");
		}
	}
	
	public ResponseEntity<ResponseStructure<Book>> getBookByAuthorAndTitle(String author,String title)
	{
		Optional<Book> opt = bookDao.getBookByAuthorAndTitle(author,title);
		ResponseStructure<Book> response = new ResponseStructure<Book>();
		
		if(opt.isPresent())
		{
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("The Book records for author:"+author+" is retrieved.");
			response.setData(opt.get());
			
			return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.FOUND);
		}
		else {
			throw new NoRecordAvailableException("The Book records for author:"+author+" and title:"+title+" is not available in DB.");
		}	

	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByPriceGreaterThan(Double price)
	{
		List<Book> books = bookDao.getBookByPriceGreaterThan(price);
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
	
	
	//Find Book By Availability
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByAvailability(){
		List<Book> books = bookDao.getBookByAvailability();
		if(!(books.isEmpty()))
		{
			ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All Books have been fecthed Based on Availability");
			response.setData(books);
			return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.CREATED);
		}
		else 
		{
			throw new NoRecordAvailableException("No Book Data in the Database with Availability");
		}
	}
	
	//Find Book By Genre
	public ResponseEntity<ResponseStructure<List<Book>>> getBookByGenre(String genre){
		List<Book> books = bookDao.getBookByGenre(genre);
		if(!(books.isEmpty()))
		{
			ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All Books have been fecthed Based on Genre "+genre);
			response.setData(books);
			return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.CREATED);
		}
		else 
		{
			throw new NoRecordAvailableException("No Book Data in the Database with Genre "+genre);
		}
	}
	
	//Find Book By Published Year
		public ResponseEntity<ResponseStructure<List<Book>>> getBookByPublishedYear(Integer publishedYear){
			List<Book> books = bookDao.getBookByPublishedYear(publishedYear);
			if(!(books.isEmpty()))
			{
				ResponseStructure<List<Book>> response=new ResponseStructure<List<Book>>();
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("All Books have been fecthed Based on PublishedYear "+publishedYear);
				response.setData(books);
				return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.CREATED);
			}
			else 
			{
				throw new NoRecordAvailableException("No Book Data in the Database with PublishedYear "+publishedYear);
			}
		}
	
	
	
	
	
	
	
	
	
	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(Integer pageNumber,Integer pageSize)
	{
		Page<Book> books = bookDao.getBookByPagination(pageNumber, pageSize);
		ResponseStructure<Page<Book>> response = new ResponseStructure<Page<Book>>();
		
		if(!books.isEmpty()) 
		{
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Records retrieved with Pagination");
			response.setData(books);
			
			return new ResponseEntity<ResponseStructure<Page<Book>>>(response,HttpStatus.FOUND);
		}
		else
		{
			throw new NoRecordAvailableException("Database Don't have Records");
		}
	}


	public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(String field) {
		List<Book> books = bookDao.getBookBySorting(field);
		ResponseStructure<List<Book>> response = new ResponseStructure<List<Book>>();
		
		if(!books.isEmpty()) 
		{
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Records of Books are Sorted By "+field);
			response.setData(books);
			
			return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.FOUND);
		}
		else
		{
			throw new NoRecordAvailableException("Database Don't have Records");
		}
	}


	public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(Integer pageNumber,
			Integer pageSize, String field) {
		Page<Book> books = bookDao.getBookByPaginationAndSorting(pageNumber, pageSize,field);
		ResponseStructure<Page<Book>> response = new ResponseStructure<Page<Book>>();
		
		if(!books.isEmpty()) 
		{
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Records retrieved with Pagination And Sorted By "+field);
			response.setData(books);
			
			return new ResponseEntity<ResponseStructure<Page<Book>>>(response,HttpStatus.FOUND);
		}
		else
		{
			throw new NoRecordAvailableException("Database Don't have Records");
		}
	}

}
