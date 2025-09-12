package Functions;

public class FDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
		int b = 20;
		add(a,b);
//		System.out.println(a+" "+b);

	}
	
	public static void add(int a,int b) {
//		int a = 10;
//		int b = 20;
		int s = sub(a,b);
		int c = s+b;
		System.out.println(c);
	}
	
	public static int sub(int a,int b)
	{
		int c = a-b;
		System.out.println(c);
		return c;
	}
	
	
	
	
	
	

}
