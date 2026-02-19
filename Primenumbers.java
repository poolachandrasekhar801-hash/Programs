package Numbersystem;

public class Primenumbers {

	public static void main(String[] args) {
		int n=5;
		boolean res=isprime(n);
		if(res==true)
			System.out.println("primenum");
		else
			System.out.println("not");
	}
	static boolean isprime(int n);
	{
		int count=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
				count++;
		}
		if(count==2)
			return true;
		else
			return false;
	}
}
