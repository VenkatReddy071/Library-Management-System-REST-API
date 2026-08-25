package com.example.demo.repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.MemberEntity;

@Repository
public interface MembersRepositry extends JpaRepository<MemberEntity, Integer>{

	Optional<MemberEntity> findByEmail(String email);
}
