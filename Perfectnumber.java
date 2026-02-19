package Numbersystem;

public class Perfectnumber {

	public static void main(String[] args) {
		int n=27;
		isperfectno(n);
	}
	static void isperfectno(int a)
	{
		int sum=0;
		for(int i=1;i<=a/2;i++)
		{
			if(a%i==0)
				sum=sum+i;
		}
		if(sum==a)
			System.out.println("perfect no");
		else
			System.out.println("not");
	}
}
