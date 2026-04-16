package Nandhu;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MultiThread extends Thread{	
		
	public static void main(String[] args) throws InterruptedException 
	{
		int[] ar= {23,40,31,55,17,44,90,29,33,71};
		// {(0,2),(3,6),(7,9)}
		Scanner sc= new Scanner(System.in);
		try {
			if(sc.hasNextInt())
			{
			//o/p     23 31
			//o/p    17
			//o/p    29 71
			int s=sc.nextInt();
			int e=sc.nextInt();
			for(int i=s;i<=e;i++)
			{
				prime(ar[i]);
			}
			  main(args);
		}
		}catch(InputMismatchException e)
		{
			System.out.println("enter valid query");
			main(args);
		}
	}
	static void prime(int n)
	{
		int count=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
			  count++;
			}
		}
		if(count==2)
		{
			System.out.println(n);
		}
	}

}
interface Mine
{
	default void add()
	{
		
	}
}
