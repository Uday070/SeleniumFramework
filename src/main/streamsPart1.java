package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class streamsPart1 {
	//Count the number of names starting with Alphabet A in list
	//@Test
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		ArrayList<String> names = new ArrayList<String>();
//		names.add("Abhijeet");
//		names.add("Rahul");
//		names.add("Abhishek");
//		names.add("Ayush");
//		names.add("Ram");
//		int count = 0;
//		for(int i=0;i<names.size();i++) {
//			String actual = names.get(i);
//			if(actual.startsWith("A")) {
//				count++;
//			}
//		}
//		System.out.println(count);
		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Rahul");
		names.add("Abhisheka");
		names.add("Ayush");
		names.add("Rama");
		//there is no life for intermediate op if there is no terminal op
		//terminal op will execute only if inter op (filter) returns true
		//We can create stream
		//how to use filter in stream API
		Long c = names.stream().filter(s->s.startsWith("A")).count();
		System.out.println(c);
		long d = Stream.of("Abhijeet","Rahul","Abhishek","Ayush","Ram").filter(s->
		{
			return s.startsWith("A");
			
			}).count();
		System.out.println(d);
		//names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		//print names which have last letter 'a' with Uppercase
		//names.stream().filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		names.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		List<String> names1 = Arrays.asList("Flash","Batman","Supes");
		//Merging 2 streams
		Stream<String> dope = Stream.concat(names.stream(), names1.stream());
		dope.forEach(s->System.out.println(s));
		//boolean flag = dope.anyMatch(s->s.equalsIgnoreCase("Flash"));
		//Assert.assertTrue(flag);
		//conversion to list
		List<String>ls=Stream.concat(names.stream(), names1.stream()).collect(Collectors.toList());
		System.out.println(ls.get(0));
		List<Integer> num = Arrays.asList(2,3,4,2,1,3,2,5,3,9,7);
		//print unique numbers
		//sort the array - 3rd index
		num.stream().distinct().sorted().forEach(s->System.out.println(s));
		List<Integer>n = num.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(n.get(3));
	}
}
