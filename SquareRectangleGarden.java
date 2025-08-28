import java.util.Scanner;
 class SquareRectangleGarden{
	 
	 public static void main(String args[]){
		 
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter Length of Garden");
		 int length = sc.nextInt();
		 
		 System.out.println("Enter breadth of Garden");
		 int breadth = sc.nextInt();
		 
		 if (length==breadth){
			 System.out.println("Square Garden");
		 }
		 
		 else{
			 System.out.println("Rectangular Garden");
		 }
	 }
 }
 
			 
			 