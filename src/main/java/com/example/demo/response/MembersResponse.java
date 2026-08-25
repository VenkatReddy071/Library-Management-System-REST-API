package com.example.demo.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MembersResponse {

	private Integer id;
	
	private String name;
	
	private String email;
	
	private String phoneNumber;
	
	private String memberShipDate;
	
	private String expiryDate;
	
	private LocalDateTime membersJoinedDate;
	
	private LocalDateTime renevalDate;
}
