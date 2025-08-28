import java.util.Scanner;

class MessageCharacter{

public static void main(String args[]){
	
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter Grades A,B,C,D,E");
	char grade=sc.next().toUpperCase().charAt(0);
	
	switch (grade) {
		case 'A' :
	System.out.println("Excellent");
	    break;
		
		case 'B' :
	System.out.println("Very Good");
		break;
		
		case 'c' :
	System.out.println("Good");
		break;
		
		case 'D' :
	System.out.println("Average");
		break;
		
		case 'E' :
	System.out.println("Fail");
		break;
	
	default:
	
	System.out.println("Invalid Grade");
	
	}
	sc.close();
}
}


	

