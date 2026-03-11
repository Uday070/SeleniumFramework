package main;

public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int myNum = 5;
		String website = "Uday Mehrotra";
		char letter = 'A';
		double dec = 5.66;
		boolean myCard = true;
		
		//System.out.println(myNum+" "+website+" "+letter+" "+dec+" "+myCard);
		
		// Array
		int [] arr= new int[5];
		arr[0] = 1;
		arr[1] = 4;
		arr[2] = 8;
		arr[3] = 2;
		arr[4] = 41;
		
		int[] arr2 = {3,2,1,3,2,21,34,12,13,24,1,4,24};
		//System.out.println(arr[4]);
		
		// For Loop
		for(int i = 0; i<arr.length; i++)
		{
			System.out.println(arr[i]);
		}
		for(int i = 0; i<arr2.length; i++)
		{
			System.out.println(arr2[i]);
		}
		String [] name = {"Rahul","Uday","Ayush"};
		for(int i = 0; i<name.length; i++)
		{
			System.out.println(name[i]);
		}
		
		for (String s : name) {
			System.out.println(s);
		}
	}

}
