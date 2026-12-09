package day6;

public class FunctionDemo2 {

	public static void main(String[] args) {
		
		
		
		int areaRoom1=areaOfRoom(20, 10);
		int perimeterRoom1=perimeterOfRoom(20, 10);
		System.out.println("Area of Room 1 is "+areaRoom1 + " sq fts");
		System.out.println("Perimeter of Room 1 is "+perimeterRoom1 + " sq fts");
		
		int areaRoom2=areaOfRoom(30, 12);
		System.out.println("Area of Room 2 is "+areaRoom2 + " sq fts");
		
		int areaRoom3=areaOfRoom(30, 20);
		System.out.println("Area of Room 3 is "+areaRoom3 + " sq fts");
		
		int areaRoom4=areaOfRoom(50, 20);
		System.out.println("Area of Room 4 is "+areaRoom4 + " sq fts");
	}
	
	
	public static int areaOfRoom(int length,int width)
	{
		return length*width;
	}
	
	public static int perimeterOfRoom(int length,int width)
	{
		return 2*(length+width);
	}

}
