package Lab1;

public class Age {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age = 50;
		if(age < 18)
		{
			int i = 0;
			System.out.println("Child");
			if(age == 10)
			{
				System.out.println(i);
			}
		}
		else if (age < 60)
		{
			System.out.println("Adult");
		}
		else {
			System.out.println("Senior Citizen");
		}
		
//		System.out.println(i);

	}

}
