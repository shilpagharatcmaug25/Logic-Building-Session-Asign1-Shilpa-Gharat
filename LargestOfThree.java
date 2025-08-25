class LargestOfThree {
	public static void main(String args[]){
		
		int n1=45;
		int n2=20;
		int n3=50;
		
		if (n1>=n2 && n1>=n3){
			System.out.println("The largest Number is = " + n1);
		}
		else if (n2>=n1 && n2>=n3)
		{
			System.out.println("The largest Number is = " + n2);
		}
		else 
		{
			System.out.println("The largest Number is = " + n3);
		}
	}
}
