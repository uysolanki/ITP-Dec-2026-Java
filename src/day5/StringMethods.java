package day5;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		String str = "Alice";

		char arr[] = str.toCharArray();

		System.out.println(Arrays.toString(arr));

		char arr1[] = { 'V', 'i', 'r', 'a', 't' };

		String str1 = new String(arr1);
		System.out.println(Arrays.toString(arr1)); // [V, i, r, a, t]
		System.out.println(str1); // Virat

		// check char at a particular index
		// 01234
		String str2 = "Rajkumar";

		System.out.println(str2.charAt(2)); // index --> char

		System.out.println(str2.indexOf('i')); // char --> index

		// length keyword Array
		// length() function String
		int counter = 0;
		for (int i = 0; i < str2.length(); i++) {
			if (str2.charAt(i) == 'a' || str2.charAt(i) == 'e' || str2.charAt(i) == 'i' || str2.charAt(i) == 'o'
					|| str2.charAt(i) == 'u') {
				counter++;
			}
		}

		System.out.println(str2 + " contains " + counter + " vowels");
		System.out.println(String.format("%s contains %d vowels", str2,counter));
		
		//               0     1         2         3         4         5         6    
		//           01234567890123456789012345678901234567890123456789012345678901234567801
		//String str3="java is a programming language java was developed by James java Gosling";
//		String str3="javajavajava a programming language java was developed by James java Gosling";
		String str3="programming a programming language java was developed by James java Gosling";
		String search="programming";
		int counter1=0;		//2
		int startingIndex=0;
		int index=0;
		do
		{
			index=str3.indexOf(search,startingIndex);   //index=4
			if(index!=-1)								//4!=-1  true
			{
				counter1++;
				startingIndex=index+search.length();
			}
		}while(index!=-1);
		
		System.out.println(counter1);
	}

}
