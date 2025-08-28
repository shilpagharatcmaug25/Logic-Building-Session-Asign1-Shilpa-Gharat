import java.util.Scanner;

class Election{

public static void main(String args[]){

Scanner sc = new Scanner(System.in);

System.out.print("Enter your age ; ");
int age =sc.nextInt();

String result = (age >18 )? "Eligible to vote" : "minor" ;

System.out.println("The person is  " +result);

sc.close();

}
}

