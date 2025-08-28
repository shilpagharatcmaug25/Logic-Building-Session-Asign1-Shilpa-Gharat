import java.util.Scanner;

class PosNegTernary {

public static void main(String args[]){

Scanner sc = new Scanner(System.in);

System.out.print("Enter number : " );
int num1 =sc.nextInt();


String result = (num1 > 0) ? "Positive"
              : (num1 < 0) ? "Negative"
              : "Zero";

        System.out.println("The number is " + result + ".");
    }
}