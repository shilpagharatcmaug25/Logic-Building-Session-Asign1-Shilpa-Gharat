import java.util.Scanner;
class ExamPassFail{
	
	public static void main(String args[]){
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Marks");
		int marks= sc.nextInt();
		
		if(marks>=35){
			System.out.println("Congratullation!!!! You are Pass");
		}
		
		else{
			
			System.out.println("Fail! Better Luck next Time");
		}
	}
}
