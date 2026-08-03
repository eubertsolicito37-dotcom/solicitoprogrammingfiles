import java.util.Scanner;
public class NumberThree {
      
	  public static void main(String[] args) {
		  Scanner myScanner = new Scanner(System.in);
		  
		  double firstTerm = 15000;
		  double diff = 3000;
		  double donors = 40;
		  double ans = 0;
		  double answer = 0;
		  System.out.print("Enter The FirstTerm: ");
		  firstTerm = myScanner.nextDouble();
		  
		  System.out.print("Enter The Difference: ");
		  diff = myScanner.nextDouble();
		  
		  System.out.print("Enter The Donors: ");
		  donors = myScanner.nextDouble();
		  
		  ans = firstTerm + diff * (donors-1);;
		  
		  answer = donors/2 * (firstTerm + ans);
		  
		  System.out.println("FirstTerm is: " + firstTerm);
		  System.out.println("difference is: " + diff);
		  System.out.println("Total of donors is: " + donors);
		  System.out.println("The 12th donors donated is: " + ans);
		  System.out.println("The Total amount of donated: " + answer);
		  
		 
	  }//end of main method
}//end of class