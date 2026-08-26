package com.example.demo.service;



import com.example.demo.request.CreateBookRequest;
import com.example.demo.request.FiltersRequest;
import com.example.demo.response.BooksResponse;
import com.example.demo.response.PagedResponse;
import com.example.demo.response.Response;


public interface BooksService<T> {

	Response createBook(CreateBookRequest bookRequest);
	PagedResponse<BooksResponse> getAllBooks(FiltersRequest request);
	BooksResponse findBookById(Integer id);
	Response updateBookById(CreateBookRequest request,Integer bookId);
	Response deleteBookById(Integer id);
	
}
