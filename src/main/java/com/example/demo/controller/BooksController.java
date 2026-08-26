package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.micrometer.observation.autoconfigure.ObservationProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.request.CreateBookRequest;
import com.example.demo.request.FiltersRequest;
import com.example.demo.response.BooksResponse;
import com.example.demo.response.PagedResponse;
import com.example.demo.response.Response;
import com.example.demo.service.BooksService;
import com.example.demo.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BooksController {

	@Autowired
	private BooksService booksService;
	
	@PostMapping("/create-book")
	public ResponseEntity<ApiResponse<Response>> createBook(@Valid @RequestBody CreateBookRequest bookRequest){
		Response res=booksService.createBook(bookRequest);
		ApiResponse<Response> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	@PostMapping("/get-all-books")
	public ResponseEntity<ApiResponse<PagedResponse<BooksResponse>>> getAllBooks(@RequestBody FiltersRequest request){
		PagedResponse<BooksResponse> res=booksService.getAllBooks(request);
		ApiResponse<PagedResponse<BooksResponse>> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
	@GetMapping("/get-book-by-id/{id}")
	public ResponseEntity<ApiResponse<BooksResponse>> fingBookById(@PathVariable("id")Integer id){
		BooksResponse bookRes=booksService.findBookById(id);
		ApiResponse<BooksResponse> res=ApiResponse.success(bookRes);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	@PutMapping("/update-book-by-id/{id}")
	public ResponseEntity<ApiResponse<Response>> updateBookById(@PathVariable("id")Integer id,@Valid @RequestBody CreateBookRequest bookRequest){
		Response bookRes=booksService.updateBookById(bookRequest, id);
		ApiResponse<Response> res=ApiResponse.success(bookRes);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete-book-by-id/{id}")
	public ResponseEntity<ApiResponse<Response>> deleteBookById(@PathVariable("id")Integer id){
		Response res=booksService.deleteBookById(id);
		ApiResponse<Response> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
	
}
