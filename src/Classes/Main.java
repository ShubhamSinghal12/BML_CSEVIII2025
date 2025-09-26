package Classes;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Person p = new Person("Shubham",28);
		Person p1 = p;
		Person p2 = new Person();
		
		p.introduceYourself("SSS");
		
//		System.out.println(p1);
//		System.out.println(p2);
//		
//		p.name = "Shubham";
//		p.age = 28;
//		
//		p2.name = "Bhaya";
//		p2.age = 20;
//		
//		System.out.println(p.name+" "+p.age);
//		System.out.println(p2.name+" "+p2.age);
//		System.out.println(p1.name+" "+p1.age);
//		
//		p1.introduceYourself("Megha");
//		p2.introduceYourself("Koyal");
		
		add(100.5f,200.0f);
		
	}
	
	public static void add(int a)
	{
		System.out.println(a+10);
	}
	public static void add(int a,int b)
	{
		System.out.println(a+b);
	}
	public static void add(float a,float b)
	{
		System.out.println(a+b);
	}

}
