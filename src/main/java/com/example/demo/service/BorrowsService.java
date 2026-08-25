package com.example.demo.service;

import java.util.List;

import com.example.demo.request.FiltersRequest;
import com.example.demo.request.MakeABorrow;
import com.example.demo.request.UpdateBorrowRequest;
import com.example.demo.response.BorrowResponse;
import com.example.demo.response.Response;

public interface BorrowsService {

	Response createBorrow(MakeABorrow borrow);
	Response updateBorrow(UpdateBorrowRequest request);
	List<BorrowResponse> findAllBorrows(FiltersRequest request);
	List<BorrowResponse> findBorrowsByMembersId(Integer id);
	List<BorrowResponse> findBorrowsByBookId(Integer id);
	Response deleteBorrow(Integer id);
}
