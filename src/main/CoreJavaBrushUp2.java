package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = {1,2,3,4,5};
		int count = 0;
		System.out.println(numbers[0]);
		System.out.println(numbers[4]);
		for (int i=4; i >= 0 ;i-- ){
		    System.out.println(numbers[i]);
		    count++;
		} 
		System.out.println(count);
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("One");
		a.add("Two");
		a.add("Three");
		a.add("Four");
		System.out.println(a.get(3));
		for(int i=0; i<a.size();i++) {
			System.out.println(a.get(i));
		}
		for(String val :a) {
			System.out.println(val);
		}
		String [] name = {"Rahul","Uday","Ayush"};
		List<String> nameArrayList = Arrays.asList(name);
		System.out.println(nameArrayList.contains("Uday"));
	}

}
