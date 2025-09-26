package StringDemo;

import java.util.*;

public class StringsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String s1 = "Hello";
//		String s2 = "Hello";
//		String s3 = new String("Hello");
//		System.out.println(s1 == s2);
//		System.out.println(s1 == s3);
//		System.out.println(s1);
//		System.out.println(s2);
//		System.out.println(s3);
//		System.out.println(s1.equals(s2));
//		System.out.println(s1.equals(s3));
		
		
//		System.out.println(s1.charAt(3));
//		System.out.println(s1.length());
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your String: ");
////		String s = sc.next();
////		char ch = sc.next().charAt(0);
		String s = sc.nextLine();
//		System.out.println(s);
//		System.out.println(s.concat(" Bye Bye"));
//		System.out.println(s + " Bye Bye" + 1000);
//		System.out.println(10 + "Hello" + 20);
//		System.out.println(10+20+"Hello");
		
		
//		System.out.println(s.startsWith("Helo"));
//		System.out.println(s.endsWith("ld"));
//		
//		System.out.println(s.indexOf("lll"));
		String s1 = s.replace('l','X');
		System.out.println(s1);
//		System.out.println(s.replace("ll", "X"));
//		System.out.println(s.toLowerCase());
//		System.out.println(Arrays.toString(s.split("ll")));
		
		
		
//		System.out.println(reverseWords("The Sky is Blue"));
	}
	
	
	public static String reverseWords(String st)
	{
		String ans = "";
		String[] words = st.split(" ");
		for(int i = words.length - 1; i > 0; i--)
		{
			ans += words[i] + " ";
		}
		
		return ans+words[0];
	}
	
	public static boolean palindrome(String st)
	{
		int i = 0;
		int j = st.length()-1;
		
		while(i < j)
		{
			if(st.charAt(i) != st.charAt(j))
			{
				return false;
			}
			
			i++;
			j--;
		}
		
		return true;
	}
	
	
	
	

}
