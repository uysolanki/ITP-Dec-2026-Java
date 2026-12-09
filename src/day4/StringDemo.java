package day4;

public class StringDemo {

	public static void main(String[] args) {
		//String literal
		//String name="Alice";
		
		//String Object
		//String name1=new String("Ben");
		
		
		String name="Alice";
		String name1="Alice";
		String name2=new String("Alice");
		String name3=new String("Alice");
		String name4="Ben";
		String name5="ben";
		
		System.out.println(name2.equals(name1));
		System.out.println(name2==name1);
		System.out.println(name==name1);
		System.out.println(name4.equals(name5));
		System.out.println(name4.equalsIgnoreCase(name5));
		
		
		

	}

}
