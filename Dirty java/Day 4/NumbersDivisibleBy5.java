public class NumbersDivisibleBy5{
public static void main(String[] args){
int sum = 0;
for(int number = 1; number <= 100; number++){
if(number % 5 == 0){

sum += number;
}

}

System.out.println("The sum of all numbers from 1 to 100 that are divisible by 5 is : " + sum);

}
}
