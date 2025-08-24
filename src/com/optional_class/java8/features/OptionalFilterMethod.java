package com.optional_class.java8.features;

import java.util.Optional;

public class OptionalFilterMethod {

	public static void main(String[] args) {
		Optional<String> value=getName();
		//This filter method check if value is present and value is matching with Predicate 
		//then returns optional<T> value in result
		//otherwise returns NoSuchElementException
		Optional<String>verifiedContainer=value.filter(
					//Predicate
					val->val.equalsIgnoreCase("Anshuman Awasthi")
				).or(
						()->Optional.of("Value is not matching")
					);
				
		System.out.print(verifiedContainer.get());
	}
	
	public static Optional<String> getName() {
		String name=null;
		if(name==null) { 
			return Optional.empty();
		}
		else{
			return Optional.of(name);
		}
	}

}
