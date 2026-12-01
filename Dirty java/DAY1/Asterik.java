import java.util.Scanner;
public class Asterik{
public static void main(String[] args){

Scanner input = new Scanner(System.in);



int userNumber = 0;
String space = "";

while (userNumber !=22){

System.out.print("Enter a number(1-15): ");
 userNumber = input.nextInt();
 
 if (userNumber ==22){
 	break;
 }
 
 if (userNumber <1 || userNumber >15){
 System.out.println("INVALID NUMBER!!!");
 }
 for(int count = 0 ; count < userNumber; count++){
space += "*";

 }
space += "\n";
  
 }
 System.out.print(space);
 
 

 
 
 }
 
 
}








