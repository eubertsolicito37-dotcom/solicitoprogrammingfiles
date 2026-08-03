import java.util.Scanner;
public class GeometricSequenceDemo2 {
      
	  public static void main(String[] args) {
		  
		 Scanner myScanner = new Scanner(System.in);
		 double amount = 0;
		 double ratio = 0;
		 int year = 0;
		 double lastTerm = 0;
		 
		 System.out.print("Enter the amount: ");
		 amount = myScanner.nextDouble();
		 
		 System.out.print("Enter the ratio: ");
		 ratio = myScanner.nextDouble();
		 
		 System.out.println("Enter the year: ");
		 year = myScanner.nextInt();
		 
		 
		 lastTerm = amount * Math.pow (1+ratio /100, year);
		 
		 System.out.println("Amount: " + amount);
		 System.out.println("Ratio: " + ratio);
		 System.out.println("Year: " + year);
		 
		 System.out.println("The value of last term is : " + lastTerm);
		 
	  }//end of main method
}//end of class
		
		 