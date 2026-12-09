package day7;

public class VIPNumber {

	public static void main(String[] args) {
		int iterationCount=0;
		for(int i=1000;i<=9999;i++)
		{
			iterationCount++;
			int flag=0;
			for(int j=2;j<=10;j++)
			{
				if(i%j!=0)
				{
					flag=1;
					break;
				}
			}
			if(flag==0)
			{
				System.out.println(i);
				break;
			}
		}
		System.out.println(iterationCount);
	}
}
