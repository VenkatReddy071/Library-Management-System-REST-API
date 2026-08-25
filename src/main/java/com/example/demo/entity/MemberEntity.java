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
@Table(name="members_table")
public class MemberEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	
	private String email;
	
	private String phoneNumber;
	
	private String memberShipDate;
	
	private String expiryDate;
	
	private LocalDateTime membersJoinedDate;
	
	private LocalDateTime renevalDate;
	
	@OneToMany(
	        mappedBy = "membersBarrow",
	        cascade = CascadeType.ALL
	    )
	    private List<BorrowEntity> borrowEntities;
}
