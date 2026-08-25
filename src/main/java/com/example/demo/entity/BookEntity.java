package com.example.demo.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="books_table")
public class BookEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String bookName;
	
	private String author;
	
	private Integer totalCopies;
	
	private Integer avaliableCopies;
	
	private LocalDateTime bookEnteredDate;
	
	@OneToMany(mappedBy = "books",cascade = CascadeType.ALL)
	private List<BorrowEntity> barrowBook;
	

}
