import java.util.Scanner;

class OldestandYoungest{

public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter age of Friend 1:");
	int age1 =sc.nextInt();
	
	System.out.println("Enter age of Friend 2:");
	int age2 =sc.nextInt();
	
	System.out.println("Enter age of Friend 3:");
	int age3 =sc.nextInt();
	
int oldest=age1;


if (age2>oldest){
	
	oldest=age2;
}
if (age3> oldest){
	
	oldest=age3;
}

int youngest=age1;

if (age2<youngest){
	youngest= age2;
}

if (age3<youngest){
	youngest = age3;
	
}

System.out.println("Oldest age is : " + oldest);

System.out.println("Youngest age is : " +youngest);

}
}

