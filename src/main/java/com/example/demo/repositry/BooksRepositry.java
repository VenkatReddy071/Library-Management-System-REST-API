package com.example.demo.repositry;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.BookEntity;

@Repository
public interface BooksRepositry extends JpaRepository<BookEntity, Integer>, JpaSpecificationExecutor
<BookEntity>{

	
	Optional<BookEntity> findByBookNameAndAuthor(String bookName,String author);
}
