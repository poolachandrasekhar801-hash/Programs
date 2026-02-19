package Numbersystem;
import java.util.Scanner;
public class Primenumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num=sc.nextInt();
		boolean isprime=true;
		if(num<=1) {
			isprime=false;
		}
		else {
			for(int i=2;i<=Math.sqrt(num);i++) {
				if(num%i==0) {
					isprime=false;
					break;
				}
			}
		}
		if(isprime) {
			System.out.println(num+"is a prime number.");
		}
		else {
			System.out.println(num+"is not aprime number.");
		}
		sc.close();
	}
}
