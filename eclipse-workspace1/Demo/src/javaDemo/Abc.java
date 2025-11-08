package javaDemo;

public class Abc {

	public static void main(String[] args) {
		String A="gadag";
		String B="";
		
		int C=A.length();
		for(int i=C-1;i>=0;i--)
		{
			B=B+A.charAt(i);
		}
        System.out.println(B);
        
        if(A.equals(B))
        {
        	System.out.println("palindrome");
        }
        else
        {
        	System.out.println("palindrome is not palindrome");
        }
	}

}
