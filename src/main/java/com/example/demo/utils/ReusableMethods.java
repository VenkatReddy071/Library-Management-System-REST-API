package com.example.demo.utils;

import org.springframework.stereotype.Controller;

import com.example.demo.entity.BookEntity;
import com.example.demo.entity.MemberEntity;
import com.example.demo.response.BooksResponse;
import com.example.demo.response.MembersResponse;
import com.example.demo.response.Response;

@Controller
public class ReusableMethods {

	public Response mapResponse(String message,String code) {
		Response res=new Response();
		res.setResponseCode(code);
		res.setResponseMessage(message);
		return res;
	}
	
	public MembersResponse mapResponse(MemberEntity request) {
		MembersResponse res=new MembersResponse();
		res.setEmail(request.getEmail());
		res.setExpiryDate(request.getExpiryDate());
		res.setId(request.getId());
		res.setMemberShipDate(request.getMemberShipDate());
		res.setMembersJoinedDate(request.getMembersJoinedDate());
		res.setName(request.getName());
		res.setPhoneNumber(request.getPhoneNumber());
		res.setRenevalDate(request.getRenevalDate());
		return res;
	}
	public BooksResponse mapResponseBook(BookEntity request) {
		BooksResponse res=new BooksResponse();
		res.setAuthor(request.getAuthor());
		res.setAvaliableCopies(request.getAvaliableCopies());
		res.setBookEnteredDate(request.getBookEnteredDate());
		res.setBookName(request.getBookName());
		res.setId(request.getId());
		res.setTotalCopies(request.getTotalCopies());
		return res;
	}
}
