package com.optional_class.java8.features;

import java.util.Optional;

public class OptionalIfPresentOrElseDemo {

	public static void main(String[] args) {
		Optional<String> value=getName();
		//ifPresent()
		value.ifPresent(st->{
			//Any number of lines of logic
		System.out.println(st.toUpperCase());
		});
		
		//IfPresentOrElse()
		 value.ifPresentOrElse((st)->System.out.println(st.toUpperCase()), ()->System.out.println("Value is not available"));
			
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
