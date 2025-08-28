import java.util.Scanner;
class GreatestofTwoTestScores{
	public static void main(String args[]){
	Scanner scanner =new Scanner(System.in);
	
	System.out.println("Enter score for test1 : ");
	int test1score = scanner.nextInt();
	
	System.out.println("Enter score for test2 : ");
	int test2score = scanner.nextInt();
	
	if (test1score > test2score){
		System.out.println("Test1 has higher score");
	}
	else if (test1score < test2score)
	{
		System.out.println("Test2 has higher score");
	}
	else{
		System.out.println("Both tests have same scores");
	}
}
}


	