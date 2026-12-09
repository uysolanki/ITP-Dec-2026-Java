package day3;

public class ByteDemo {

	public static void main(String[] args) {
		System.out.println(String.format("%-20s%5d", "Units Consumed",500));
		System.out.println(String.format("%-20s%5d", "Meter Charges", 100));
		System.out.println(String.format("%-20s%5d", "Total Bill",1000));
		System.out.println(String.format("%-20s%-20s", "Due Date","15-12-2026"));
	}

}


/*
A
Tie500
Belt700
Trouser100
Total2200

B
Tie       500
Belt      700
Trouser   100
Total     2200

C
Tie    	500
Belt   	700
Trouser	100
Total  2200
*/