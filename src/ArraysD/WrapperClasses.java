package ArraysD;

public class WrapperClasses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a = 10;
		// Auto Packing
		Integer wa = 128;
		Integer wb = 128;
		
		// Packing
//		Integer wc = new Integer(1000);
		Integer wc = Integer.valueOf(128);
		Integer wd = Integer.valueOf("123");
		
		System.out.println(wa.equals(wb));
		System.out.println(wa == wb);
		System.out.println(wa == wc);
		System.out.println(wa.equals(wc));
		System.out.println(wd);
		
		//UnPacking
		a = wa;
		int b = wb.intValue();
		
		System.out.println(a == b);

	}

}
