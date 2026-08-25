package com.example.demo.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.BorrowEntity;

@Repository
public interface BorrowRepositry extends JpaRepository<BorrowEntity,Integer>{

}
