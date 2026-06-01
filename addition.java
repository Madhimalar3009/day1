import java.util.Scanner;
class addition{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("enter 1st number");
int a=sc.nextInt();
System.out.println("enter 2nd number");
int b=sc.nextInt();
int sum=a+b;
int sub=a-b;
int product=a*b;
int module=a%b;
System.out.println("sum="+sum);
System.out.println("sub="+sub);

System.out.println("product="+product);
System.out.println("module="+module);
}
}