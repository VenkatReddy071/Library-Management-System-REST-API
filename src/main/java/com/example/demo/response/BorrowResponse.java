package com.example.demo.response;

import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.constants.BorrowStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowResponse {

	private Integer id;
	private LocalDateTime borrowDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;
    private BorrowStatus status;
    
    private BooksResponse books;
    private MembersResponse members;
}
