package com.optional_class.java8.features;

import java.util.Optional;

public class OptionalMapVsFlatMap {

	
	public static void main(String[] args) {
		Optional<String> values=Optional.of("Anshuman Awasthi");
		
		//Upper case of value with map()
		String result=values.map(
					val->val.toUpperCase()
				).get();
		System.out.println(result);
		
		
		//Nested optional objects using map()
		Optional<Optional<String>> values2=Optional.of(Optional.of("Anshuman Awasthi"));
		//Extracts nested Optinal<String> object
		Optional<String> answer=values2.map(val->val.get());
		//Now performing operation and returning String type result
		result=answer.map(val->val.toUpperCase()).get();
		System.out.println(result);
		
		
		//Nested Optional objects using flatMap() it will flat the nested Objects 
		//here flattening means directly picking up the value inside nested objects
		
		result=values2.flatMap(val->val).get().toUpperCase();
		System.out.println(result);
	}
}
