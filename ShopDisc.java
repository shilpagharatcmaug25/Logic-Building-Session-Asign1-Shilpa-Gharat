import java.util.Scanner;

class ShopDisc{

public static void main(String args[]){

Scanner sc =new Scanner (System.in);

System.out.println ("Enter total purchase amount");
double purch = sc.nextDouble();

double finalcost;

if(purch>1000){
	finalcost = purch-(purch*0.10);
}
else{
	finalcost = purch;
}

System.out.println("Final cost after discount (if applicable): " + finalcost);


}
}

	



