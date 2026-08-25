package com.example.demo.service;

import java.util.List;

import com.example.demo.request.CreateMemberRequest;
import com.example.demo.request.FiltersRequest;
import com.example.demo.response.MembersResponse;
import com.example.demo.response.Response;

public interface MembersService {

	Response createMember(CreateMemberRequest request);
	List<MembersResponse> findAllMembers(FiltersRequest request);
	MembersResponse findByMemberId(Integer id);
	Response updateMemberById(CreateMemberRequest request,Integer id);
	Response deleteMemberById(Integer id);
}
