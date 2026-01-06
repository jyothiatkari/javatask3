package javabatch82r;
import java.util.Scanner;
public class Second {
		public static void main(String args[])
		{
		Scanner s=new Scanner(System.in);
		int count=0;
		System.out.println("enter a num");
		int num=s.nextInt();
		for(int i=1;i<=num;i++)
		{
		if(num%i==0)
		{
		System.out.println(i);
		}
		}
		}


	}


