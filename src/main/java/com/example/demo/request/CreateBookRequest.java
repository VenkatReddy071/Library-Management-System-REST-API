package com.example.demo.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateBookRequest {

	
	@NotNull(message="Book Name is required.!")
	@NotBlank(message="Book Name is required.!")
    private String bookName;
	
	@NotNull(message="Author Name is required.!")
	@NotBlank(message="Book Name is required.!")
	private String author;
	
	@NotNull(message="Total Number of copies is required.!")
	private Integer totalCopies;
	
	@NotNull(message="Avaliable copies count is required.!")
	private Integer avaliableCopies;
	
	private LocalDateTime bookEnteredDate;
}
