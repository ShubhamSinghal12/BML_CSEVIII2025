package Classes;

public class Person {
	
	String name = "xyz";
	int age = -1;
	
	public Person()
	{
		name = "abc";
		age = -100;
	}
	
	public Person(String name,int age)
	{
		this.name=name;
		this.age = age;
	}
	
	
	public void introduceYourself(String name)
	{
		System.out.println(this);
		System.out.println("Hi "+name+", I am "+this.name);
	}
	
	

}
