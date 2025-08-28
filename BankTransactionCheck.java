import java.util.Scanner;

class BankTransactionCheck{
	
	public static void main(String args[]){
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Transaction amount");
		int amt = sc.nextInt();
		
		if (amt>0){
			System.out.println("Deposit transaction");
		}
		else if (amt<0)
		{
			System.out.println("withdraw Transaction");
		}
	}
}

