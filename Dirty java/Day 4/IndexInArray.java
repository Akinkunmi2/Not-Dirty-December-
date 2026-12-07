import java.util.Scanner;
public class IndexInArray{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
System.out.print("What number are u searching for in the array(1-9): ");
int userNumber = input.nextInt();

int[] numbers = {1,2,3,4,5,6,7,8,9};
int length = numbers.length;
for(int index = 0; index < length; index++){
if(userNumber == numbers[index]){
System.out.println("The index of " + userNumber + " in the array is " + index);
return;


}

}

System.out.println(-1);



}




}




