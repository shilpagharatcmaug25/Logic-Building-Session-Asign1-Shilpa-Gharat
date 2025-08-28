import java.util.Scanner;

class DayType{
	
	public static void main(String args[]){
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter day type  (1–Workday, 2–Weekend) ");
		int daytype= sc.nextInt();
		
		if (daytype==1){
			System.out.println("It's workday");
		}
		else if (daytype==2){
			System.out.println("Hooray!!!! Its weekend");
		}
		
		else{
			
			System.out.println("Invalid day type, please choose between 1 and 2");
		}
	}
}

		