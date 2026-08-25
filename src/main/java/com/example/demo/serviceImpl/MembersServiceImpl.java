package com.example.demo.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.entity.MemberEntity;
import com.example.demo.exceptions.BussinessException;
import com.example.demo.repositry.MembersRepositry;
import com.example.demo.request.CreateMemberRequest;
import com.example.demo.request.FiltersRequest;
import com.example.demo.response.MembersResponse;
import com.example.demo.response.Response;
import com.example.demo.service.MembersService;
import com.example.demo.utils.ReusableMethods;

@Service
public class MembersServiceImpl implements MembersService{

	@Autowired
	private MembersRepositry membersRepositry;
	
	@Autowired
	private ReusableMethods methods;
	
	@Override
	public Response createMember(CreateMemberRequest request) {
		Optional<MemberEntity> memberIsAlreadyExistWithEmail=membersRepositry.findByEmail(request.getEmail());
		if(memberIsAlreadyExistWithEmail.isPresent()) {
			throw new BussinessException("A member with these email is already exist", HttpStatus.FOUND.value());
		}
		membersRepositry.save(mapRequest(request));
		return methods.mapResponse("Member created successfully.!", "00");
	}
	
	@Override
	public Response deleteMemberById(Integer id) {
		Optional<MemberEntity> member=membersRepositry.findById(id);
		if(member.isEmpty()) {
			throw new BussinessException("A member with these id is not found", HttpStatus.NO_CONTENT.value());
		}
		membersRepositry.deleteById(id);
		return methods.mapResponse("Member deleted successfully", "00");
	}
	@Override
	public List<MembersResponse> findAllMembers(FiltersRequest request) {
		List<MemberEntity> allMembers=membersRepositry.findAll();
		
		return allMembers.stream().map(methods::mapResponse).toList();
	}
	@Override
	public MembersResponse findByMemberId(Integer id) {
		Optional<MemberEntity> member=membersRepositry.findById(id);
		if(member.isEmpty()) {
			throw new BussinessException("A member with these id is not found", HttpStatus.NO_CONTENT.value());
		}
		MemberEntity mem=member.get();
		return methods.mapResponse(mem);
	}
	@Override
	public Response updateMemberById(CreateMemberRequest request, Integer id) {
		Optional<MemberEntity> member=membersRepositry.findById(id);
		if(member.isEmpty()) {
			throw new BussinessException("A member with these id is not found", HttpStatus.NO_CONTENT.value());
		}
		MemberEntity existedMember=member.get();
		existedMember.setExpiryDate(request.getExpiryDate());
		existedMember.setRenevalDate(request.getRenevalDate());
		existedMember.setPhoneNumber(request.getPhoneNumber());
		existedMember.setName(request.getName());
		membersRepositry.save(existedMember);
		return methods.mapResponse("Member updated successfully.!","00");
	}
	
	public MemberEntity mapRequest(CreateMemberRequest request) {
		MemberEntity res=new MemberEntity();
		res.setEmail(request.getEmail());
		res.setExpiryDate(request.getExpiryDate());
		res.setMemberShipDate(request.getMemberShipDate());
		res.setMembersJoinedDate(request.getMembersJoinedDate());
		res.setName(request.getName());
		res.setPhoneNumber(request.getPhoneNumber());
		res.setRenevalDate(request.getRenevalDate());
		return res;
	}
	
	
}
