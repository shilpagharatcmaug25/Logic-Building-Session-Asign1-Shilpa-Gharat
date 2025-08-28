import java.util.Scanner;
 class EvenOddLockerNumber{
 
 public static void main (String args[]){
	 
	  Scanner sc = new Scanner(System.in);
	 
	 System.out.println("Enter locker Number");
	 int locknum = sc.nextInt();
	 
	 if (locknum%2==0){
		 
		 System.out.println("Even locker Number");
		 
	 }
	 else
	 {
		 System.out.println("Odd Locker Number");
		 
	 }
 }
 }
 