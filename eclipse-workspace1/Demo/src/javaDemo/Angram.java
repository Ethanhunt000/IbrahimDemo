package javaDemo;

import java.util.Arrays;

public class Angram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String A="silent";
		String B="listen";
		
		char[] Arr1=A.toCharArray();
		char[] Arr2=B.toCharArray();
		
		Arrays.sort(Arr1);
		Arrays.sort(Arr2);
		if(Arrays.equals(Arr1, Arr2))
		{
			System.out.println("angaram");
		}
		else 
		{
			System.out.println("not");
		}
	}

}
