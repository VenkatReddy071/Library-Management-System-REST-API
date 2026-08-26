package com.example.demo.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;


import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

public class GenericSpecification {

	public static <T> Specification<T> specificationWithFilters(Map<String,String>filters,Set<String>allowedFields){
		return (root,query,cb)->{
			List<Predicate> predicates=new ArrayList<>();
			if(filters!=null) {
				filters.forEach((key,value)->{
					if(value!=null && !value.isBlank() && allowedFields.contains(key)) {
						predicates.add(cb.like(cb.lower(root.get(key).as(String.class)), "%"+value.toLowerCase()+"%"));
					}
				});
			}
			return cb.and(predicates.toArray(new Predicate[0]));
		};
	}
	public static <T> Specification<T> specificationWithSearch(String search,Set<String> allowFileds) {
		return (root,query,cb)->{
			if(search==null || search.isBlank() || allowFileds.isEmpty()) {
				return cb.conjunction();
			}
			String likepattern="%"+search.toLowerCase()+"%";
			List<Predicate> predicate=allowFileds.stream().map(filed->cb.like(cb.lower(root.get(filed)).as(String.class),likepattern)).toList();
			
			return cb.or(predicate.toArray(new Predicate[0]));
		};
	}
}
