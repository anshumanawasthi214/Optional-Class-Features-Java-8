package com.optional_class.java8.features;

import java.util.Optional;

public class OptionalOrElseMethods {

	public static void main(String[] args) {
		Optional<String> value=getName();
		//or() cases->
		//1. if value is presented return the same optional value
		//2. if value is not presented then supplier functionality will produce another optional with value and return it
		String result=value.or(()->Optional.of("No value is present here.")).get().toUpperCase();
		
		System.out.println(result); 
		
		//orElse() cases->
		//1. if Value is presented, return that value	
		//2. if not presented we can configure another value and that will be returned always be String
		System.out.println(value.orElse("Value is not presented").toUpperCase());
		
		//orElseGet() cases->
		//1. if value is presented, returns that value
		//2. if not presented returns the value by using supplier functionality 
		//supplier functionality returns different values at different times
		System.out.println(value.orElseGet(()->"Value is not present").toUpperCase());
		
	
		//orElseThrow() cases->
		//1. if value is presented, returns that value
		//2. if value not presented throws exception NoSuchElementException
		System.out.println(value.orElseThrow( ).toUpperCase());
		
		//orElseThrow() cases->
		//1. if value is presented, returns that value
		//2. if value not presented throws exception produced by exception Supplying function
		try {
			System.out.println(value.orElseThrow(()->new Exception("No value found Exception")));
		}
		catch(Exception e) {	
			e.printStackTrace();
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
