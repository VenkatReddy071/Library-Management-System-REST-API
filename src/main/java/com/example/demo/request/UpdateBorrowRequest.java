package com.example.demo.request;

import com.example.demo.constants.BorrowStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateBorrowRequest {

    private Integer id;
	
	private Integer bookId;
	
	private Integer memberId;
	
	private Integer numberOfCopies;
	
	private BorrowStatus status;
}
