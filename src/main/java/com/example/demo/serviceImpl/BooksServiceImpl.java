package com.example.demo.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;

import com.example.demo.entity.BookEntity;
import com.example.demo.exceptions.BussinessException;
import com.example.demo.repositry.BooksRepositry;
import com.example.demo.request.CreateBookRequest;
import com.example.demo.request.FiltersRequest;
import com.example.demo.response.BooksResponse;
import com.example.demo.response.PagedResponse;
import com.example.demo.response.Response;
import com.example.demo.service.BooksService;
import com.example.demo.utils.ReusableMethods;

@Service
public class BooksServiceImpl implements BooksService{

	@Autowired
	private BooksRepositry booksRepositry;
	
	@Autowired
	private ReusableMethods methods;
	
	private static final Set<String> FILTER_FILEDS=Set.of("bookName","author");
	private static final Set<String> SORT_FILEDS=Set.of("bookName");
	@Override
	public Response createBook(CreateBookRequest bookRequest) {
		Optional<BookEntity> findBookExistWithAuthorAndBookName=booksRepositry.findByBookNameAndAuthor(bookRequest.getBookName(), bookRequest.getAuthor());
		if(findBookExistWithAuthorAndBookName.isPresent()) {
			throw new BussinessException("A Book with same book name & same author is already present", HttpStatus.FOUND.value());
		}
		BookEntity newBook=mapRequesToEntity(bookRequest);
		BookEntity createBook=booksRepositry.save(newBook);
		return methods.mapResponse("New Book is created successfully.!","00");
		
	}
	
	@Override
	public Response deleteBookById(Integer id) {
		Optional<BookEntity> book=booksRepositry.findById(id);
		if(book.isEmpty()) {
			throw new BussinessException("Book is not found with these id", HttpStatus.NO_CONTENT.value());
		}
		booksRepositry.deleteById(id);
		return methods.mapResponse("Book deleted successfully", "00");
	}
	
	@Override
	public BooksResponse findBookById(Integer id) {
		Optional<BookEntity> book=booksRepositry.findById(id);
		if(book.isEmpty()) {
			throw new BussinessException("Book is not found with these id", HttpStatus.NO_CONTENT.value());
		}
		BookEntity bookEntity=book.get();
		return methods.mapResponseBook(bookEntity);
	}
	@Override
	public PagedResponse<BooksResponse> getAllBooks(FiltersRequest request) {
		 return methods.getPagedResults(
	                booksRepositry, request, FILTER_FILEDS, FILTER_FILEDS, SORT_FILEDS, methods::mapResponseBook
	        );
	}
	@Override
	public Response updateBookById(CreateBookRequest request, Integer bookId) {
		Optional<BookEntity> book=booksRepositry.findById(bookId);
		if(book.isEmpty()) {
			throw new BussinessException("Book is not found with these id", HttpStatus.NO_CONTENT.value());
		}
		BookEntity existingBook=book.get();
		 existingBook.setBookName(request.getBookName());
	        existingBook.setAuthor(request.getAuthor());
	        existingBook.setTotalCopies(request.getTotalCopies());
	        existingBook.setAvaliableCopies(request.getAvaliableCopies());
	        
	      booksRepositry.save(existingBook);
		return methods.mapResponse("Book update successfully.!","00");
	}
	
	public BookEntity mapRequesToEntity(CreateBookRequest request) {
		BookEntity entity=new BookEntity();
		entity.setTotalCopies(request.getTotalCopies());
		entity.setAuthor(request.getAuthor());
		entity.setAvaliableCopies(request.getAvaliableCopies());
		entity.setBookEnteredDate(LocalDateTime.now());
		entity.setBookName(request.getBookName());
		return entity;
	}
	
	
	
	
}
