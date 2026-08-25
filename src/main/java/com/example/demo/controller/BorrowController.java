package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.example.demo.request.FiltersRequest;
import com.example.demo.request.MakeABorrow;
import com.example.demo.request.UpdateBorrowRequest;
import com.example.demo.response.BorrowResponse;
import com.example.demo.response.Response;
import com.example.demo.service.BorrowsService;
import com.example.demo.utils.ApiResponse;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

	@Autowired
	private BorrowsService borrowsService;
	
	@PostMapping("/new-borrow")
	private ResponseEntity<ApiResponse<Response>> createBorrow(@RequestBody MakeABorrow borrow){
		Response res=borrowsService.createBorrow(borrow);
		ApiResponse<Response> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
	@PutMapping("/update-borrow")
	private ResponseEntity<ApiResponse<Response>> updateBorrow(@RequestBody UpdateBorrowRequest borrow){
		Response res=borrowsService.updateBorrow(borrow);
		ApiResponse<Response> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
	@PostMapping("get-all-borrows")
	private ResponseEntity<ApiResponse<List<BorrowResponse>>> findAllBorrows(@RequestBody FiltersRequest borrow){
		List<BorrowResponse> res=borrowsService.findAllBorrows(borrow);
		ApiResponse<List<BorrowResponse>> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
	
	@GetMapping("get-all-borrows-by-member/{id}")
	private ResponseEntity<ApiResponse<List<BorrowResponse>>> findAllBorrowsByMemberId(@PathVariable("id") Integer id){
		List<BorrowResponse> res=borrowsService.findBorrowsByMembersId(id);
		ApiResponse<List<BorrowResponse>> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	
	@GetMapping("get-all-borrows-by-book/{id}")
	private ResponseEntity<ApiResponse<List<BorrowResponse>>> findAllBorrowsByBook(@PathVariable("id") Integer id){
		List<BorrowResponse> res=borrowsService.findBorrowsByBookId(id);
		ApiResponse<List<BorrowResponse>> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	@DeleteMapping("/delete-borrow/{id}")
	private ResponseEntity<ApiResponse<Response>> deleteBorrow(@PathVariable("id") Integer id){
		Response res=borrowsService.deleteBorrow(id);
		ApiResponse<Response> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
}
