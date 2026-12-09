package day6;

public class CompareToDemo {

	public static void main(String[] args) {
		String s1="Apple";  //108
		String s2="Appy";   //121
		String s3="Apple"; 
		
		int n1=s1.compareTo(s2);
		System.out.println(n1);
		
		int n2=s2.compareTo(s1);
		System.out.println(n2);
		
		StringBuffer  sbf1=new StringBuffer("Apple");
		StringBuilder sbd1=new StringBuilder("Apple");
		

		System.out.println(s1.contentEquals(sbf1));
		System.out.println(s1.contentEquals(sbd1));
	}

}


//A = 65
//Z = 90
//65-90 = -25



//Jan Feb March Apr May
//Feb Jan March Apr May
//Feb Jan March Apr May
//Apr Jan March Feb May
//Apr Jan March Feb May

//    Jan March Feb May
//    Jan March Feb May
//    Feb March Jan May
//    Feb March Jan May

//        March Jan May
//        Jan 	Mar May
//        Jan	Mar May

//              Mar May

//                  May