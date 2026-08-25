package com.example.demo.service;

import java.util.List;

import com.example.demo.request.CreateBookRequest;
import com.example.demo.request.FiltersRequest;
import com.example.demo.response.BooksResponse;
import com.example.demo.response.Response;


public interface BooksService {

	Response createBook(CreateBookRequest bookRequest);
	List<BooksResponse> getAllBooks(FiltersRequest request);
	BooksResponse findBookById(Integer id);
	Response updateBookById(CreateBookRequest request,Integer bookId);
	Response deleteBookById(Integer id);
	
}
