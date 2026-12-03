import java.util.Scanner;
public class NumberGame{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
int secretNumber = 154;

while(true){
	System.out.print("Guess the correct number: ");
	
	 int numberGuess = input.nextInt();
	if(numberGuess == secretNumber){
		System.out.println("Correct! you win");
		break;
	}
	if(numberGuess < secretNumber){
		System.out.println("Too low");
	
		continue;
	}
	else{
		System.out.println("Too High");
		continue;
		}
}
}


}




