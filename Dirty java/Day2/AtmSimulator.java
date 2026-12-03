import java.util.Scanner;
public class AtmSimulator{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
int balance = 1000;

while (true){
System.out.print("""
===== ATM OPTIONS =======
1. deposit
2. withdraw
3. checkbalance
0. exit

""");
System.out.print("Enter option(0-3): ");
int option = input.nextInt();

switch(option){
case 1:
System.out.print("Enter amount to deposit: ");
int deposit = input.nextInt();
balance = balance + deposit;
System.out.println("Your new balance is " + balance);
break;
case 2:
System.out.print("Enter amount to withdraw: "); 
int withdraw = input.nextInt();
if(withdraw > balance){

System.out.println("Insufficient fund");
}
else{
balance = balance - withdraw ;

System.out.println("Your balance is " + balance);
}

break;
case 3:
System.out.println(" Your Balance is " + balance);
break;
case 0:
 
 return;
default:
System.out.println("invalid option");
}
}





}

}

