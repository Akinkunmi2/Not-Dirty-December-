import java.util.Scanner;
import java.util.Arrays;

public class PrimeNumber{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
System.out.print("Enter a number: ");
int userNumber = input.nextInt();




int count = 0;
for(int number = 1; number  <= userNumber; number++){
int primeNumber= 0;

for(int  counter = 1; counter <= number; counter ++){
if(number % counter == 0){

primeNumber++;

}


}

if(primeNumber == 2){
	System.out.print(number + " ");

}
}




























//int[] array = new int[count];
//int num = 0;
//
//for(int number = 1; number  <= userNumber; number++){
//int primeNumber= 0;
//
//for(int  counter = 1; counter <= number; counter ++){
//if(number % counter == 0){
//
//primeNumber++;
//
//}
//
//
//}
//
//if(primeNumber == 2){
//	array[num++] = number;
//
//}
//}
//
//System.out.println(Arrays.toString(array));
}
}

