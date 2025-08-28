class GradeEvaluationSyst{
public static void main (String args[]){

int Maths=30;
int Science=45;
int History=45;

int sum=Maths+Science+History;
int avg=sum/3;

System.out.println("Sum of all subjects = " +sum);
System.out.println("Average of all subjects = " +avg);

if (avg>=90){
	System.out.println("Grade A");
}
else if (avg>=70 && avg<=89){
	System.out.println("Grade B");

}
else if (avg>=50 && avg<=69){
	System.out.println("Grade C");
}
else if (avg>=49 && avg<=30){
	System.out.println("Grade D");
}
else {
	System.out.println("Fail");
}
}
}