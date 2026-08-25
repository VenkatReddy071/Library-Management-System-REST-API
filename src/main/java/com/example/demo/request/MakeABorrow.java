package com.example.demo.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MakeABorrow {


	
	private Integer bookId;
	
	private Integer memberId;
	
	private Integer numberOfCopies;
	
	
}
