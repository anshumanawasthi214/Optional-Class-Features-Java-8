package com.optional_class.java8.features;

import java.util.Optional;

public class OptionalEmptyUseCase {

	
	public static void main(String args[]) {
		Optional<String> value=getName();
		
		if(value.isPresent()) {
			System.out.println(value.get().toUpperCase());

		}
		else {
			System.out.println("Please enter some value.This is not present part");
		}

		
		if(value.isEmpty()) {
			System.out.println("Please enter some value.This is empty");
		}
		else {
			System.out.println(value.get().toUpperCase());
		}
		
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
