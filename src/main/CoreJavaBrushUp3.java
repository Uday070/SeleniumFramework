package main;

public class CoreJavaBrushUp3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// String literals
		String s = "My Name is Uday";
		String s1 = "My Name is Uday";
		
		//String object
		String s2 = new String("One");
		String s3 = new String("One");
		String[] splitted = s.split("Name");
		System.out.println(splitted[0]);
		System.out.println(splitted[1]);
		System.out.println(splitted[1].trim());
		for(int i = s.length()-1;i>=0;i--) {
			System.out.println(s.charAt(i));
		}
	}

}
