package basicprograms;

import java.util.Scanner;

public class Scanner1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a year:");
		int year=sc.nextInt();
		if(year % 4 == 0)
		  
		{
			if(year % 100 ==0) 
		  {
			if(year % 400 == 0) 
			{
			System.out.println("It is a Leap year");	
		    }
			else
			{
			System.out.println("Not a Leap Year");	
			}
		 }
		else
		{
			System.out.println("It is a Leap year");
		}
  }
		else
		{
			System.out.println("Not a Leap Year");
		}
		
		sc.close();
	}
	}


