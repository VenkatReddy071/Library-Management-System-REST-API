package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.request.CreateMemberRequest;
import com.example.demo.request.FiltersRequest;

import com.example.demo.response.MembersResponse;
import com.example.demo.response.Response;
import com.example.demo.service.MembersService;
import com.example.demo.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/members")
public class MembersController {

	@Autowired
	private MembersService membersService;
	
	@PostMapping("/create-member")
	private ResponseEntity<ApiResponse<Response>> createMember(@Valid @RequestBody CreateMemberRequest request){
		Response response=membersService.createMember(request);
		ApiResponse<Response> res=ApiResponse.success(response);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	@PostMapping("/get-all-members")
	public ResponseEntity<ApiResponse<List<MembersResponse>>> getAllMembers(@RequestBody FiltersRequest request){
		List<MembersResponse> res=membersService.findAllMembers(request);
		ApiResponse<List<MembersResponse>> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	@GetMapping("find-member-by-id/{id}")
	public ResponseEntity<ApiResponse<MembersResponse>> fingMemberById(@PathVariable("id")Integer id){
		MembersResponse bookRes=membersService.findByMemberId(id);
		ApiResponse<MembersResponse> res=ApiResponse.success(bookRes);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	@PutMapping("/update-member-by-id/{id}")
	public ResponseEntity<ApiResponse<Response>> updateMemberById(@PathVariable("id")Integer id,@Valid @RequestBody CreateMemberRequest bookRequest){
		Response bookRes=membersService.updateMemberById(bookRequest, id);
		ApiResponse<Response> res=ApiResponse.success(bookRes);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete-member-by-id/{id}")
	public ResponseEntity<ApiResponse<Response>> deleteMemberById(@PathVariable("id")Integer id){
		Response res=membersService.deleteMemberById(id);
		ApiResponse<Response> response=ApiResponse.success(res);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
}
