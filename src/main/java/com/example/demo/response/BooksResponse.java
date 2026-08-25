package com.example.demo.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BooksResponse {

	private Integer id;
    private String bookName;
	
	private String author;
	
	private Integer totalCopies;
	
	private Integer avaliableCopies;
	
	private LocalDateTime bookEnteredDate;
}
