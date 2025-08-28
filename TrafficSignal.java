import java.util.Scanner;

class TrafficSignal {

public static void main(String args[]){

Scanner sc=new Scanner(System.in);

System.out.println("Enter traffic light color");
String color = sc.nextLine().trim().toLowerCase();

switch (color) {
	
case "red" :
System.out.println("STOP");
break;

case "yellow" :
System.out.println("SLOW DOWN");
break;


default:
System.out.println("INVALID COLOR");

}
sc.close();

}
}


