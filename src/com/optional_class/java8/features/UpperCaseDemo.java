package com.optional_class.java8.features;

import java.util.Optional;

public class UpperCaseDemo {

	
	public static void main(String args[]) {
		Optional<String> value=getName();
		
		System.out.println(value.get().toUpperCase());
		
		
	}
	public static Optional<String> getName() {
		return Optional.of("anshuman awasthi");
	}
}
