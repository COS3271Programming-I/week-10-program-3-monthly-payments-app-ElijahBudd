package myProjects;

import java.util.Scanner;

public class Monthly_Payments_App {
	static Scanner userinput = new Scanner(System.in);
		static double computePayment(
	                   	  double loanAmt,
	                      double rate,
	                      int years) {
			double r = rate / 1200;
			int n = years * 12;
			
			double partial1 = Math.pow((1 + r), n);
			double denominator = partial1 - 1;
			double numerator = loanAmt * r * partial1;
			double answer = numerator / denominator;
			
			return answer;
		}

		public static void main (String[] args){  
			 System.out.println("Welcome to Monthly Mortgage Calculator");
			 System.out.print ("\nEnter principle: ");
			 double a = userinput.nextDouble();
			 System.out.print ("Enter yearly interest rate without percent: ");
			 double b = userinput.nextDouble();
			 System.out.print ("Enter number of years: ");
		     int c = userinput.nextInt();
		     System.out.printf("%nThe monthly payment is $%.2f%n", computePayment(a, b, c));
		}
}
