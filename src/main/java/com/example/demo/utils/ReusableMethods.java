package com.example.demo.utils;


import java.util.List;
import java.util.Set;
import java.util.function.Function;

import org.apache.juli.logging.Log;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Controller;

import com.example.demo.entity.BookEntity;
import com.example.demo.entity.MemberEntity;
import com.example.demo.request.FiltersRequest;
import com.example.demo.response.BooksResponse;
import com.example.demo.response.MembersResponse;
import com.example.demo.response.PagedResponse;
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
	
	public <T,R> PagedResponse<R> getPagedResults(JpaSpecificationExecutor<T>repositry,FiltersRequest request,Set<String>allowedFilterFileds,Set<String>allowSearchFileds,Set<String>allowSortFileds,Function<T,R>mapper){
		
		String sortBy=allowSortFileds.contains(request.getSortBy())?request.getSortBy():"id";
		Sort sort ="desc".equalsIgnoreCase(request.getSortDirection())? Sort.by(sortBy).descending() :Sort.by(sortBy).ascending();
		
		Pageable pageable=PageRequest.of(request.getPage(), request.getSize(), sort);
		
		Specification<T>spec=Specification.where(GenericSpecification.<T>specificationWithFilters(request.getFilers(), allowedFilterFileds)).and(GenericSpecification.specificationWithSearch(request.getSearch(), allowSearchFileds));
		
		Page<T> pageData=repositry.findAll(spec, pageable);
		
		List<R>content=pageData.getContent().stream().map(mapper).toList();
		
		return new PagedResponse<>(content,pageData.getNumber(),pageData.getSize(),pageData.getTotalElements(),pageData.getTotalPages(),pageData.isLast());
		
	}
}
