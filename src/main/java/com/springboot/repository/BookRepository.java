package com.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.springboot.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{
	
	//fetch all books based on author
	List<Book> findByAuthor(String Author);
	
	//fetch all books based on author and title
	Optional<Book> findByAuthorAndTitle(String author,String title);
	
	//fetch all book with price greater than 
	List<Book> findByPriceGreaterThan(Double price);
	
	//fetch all books with price between
	List<Book> findByPriceBetween(Double start,Double end);
	
	//fetch all books based on availability
	@Query("select b from Book b where b.availability=true")
	List<Book> getBookByAvailability();
	
	//fetch book based on genre
	@Query("select b from Book b where b.genre=?1")
	List<Book> getBookByGenre(String genre);
	
	//fetch book based on publishedyear
	@Query("select b from Book b where b.publishedYear = :publisheYear")
	List<Book> getBookByPublishedYear(Integer publishedYear);
	
	

}
