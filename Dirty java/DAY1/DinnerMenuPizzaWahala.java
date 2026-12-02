import java.util.Scanner;
public  class DinnerMenuPizzaWahala{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
System.out.print("How many Number of people is interested in eating pizza = ");
int numberOfInterestedPeople = input.nextInt();
input.nextLine();
System.out.print("pizza type: ");
String pizzaType = input.nextLine();
pizzaType = pizzaType.toLowerCase();

int pizzaRemainder = 0;
int numberOfSlices = 0;
int pricePerSlice = 0;
if(pizzaType.equals("odogwu")){
 numberOfSlices = 12;
 pricePerSlice = 5200;
 int pizzaPack = numberOfInterestedPeople / numberOfSlices;
pizzaRemainder = numberOfInterestedPeople % 12;

if(pizzaRemainder != 0){
 pizzaPack =  pizzaPack + 1;


}
int pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople;
int total = pizzaPack * pricePerSlice;
System.out.println("Number of boxes to buy = " + pizzaPack + " boxes ");
System.out.println("Number left over slices after serving = " + pizzaLeft + " slices");

System.out.println("Price  = " + total);
 
}
 else if(pizzaType.equals("big boys")){
 numberOfSlices = 8;
 pricePerSlice = 4000;
 int pizzaPack = numberOfInterestedPeople / numberOfSlices;
pizzaRemainder = numberOfInterestedPeople % numberOfSlices;

if(pizzaRemainder != 0){
 pizzaPack =  pizzaPack + 1;


}
int pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople;
int total = pizzaPack * pricePerSlice;
System.out.println(pizzaLeft);
 System.out.println(total);
 

}
 else if(pizzaType.equals("small money")){
 numberOfSlices = 6;
 pricePerSlice = 2900;
 int pizzaPack = numberOfInterestedPeople / numberOfSlices;
pizzaRemainder = numberOfInterestedPeople % numberOfSlices;

if(pizzaRemainder != 0){
 pizzaPack =  pizzaPack + 1;


}
int pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople;
int total = pizzaPack * pricePerSlice;
System.out.println("Number of boxes to buy = " + pizzaPack + " boxes ");
System.out.println("Number left over slices after serving = " + pizzaLeft + " slices");

System.out.println("Price  = " + total);
 
}
 else if(pizzaType.equals("sapa size")){
 numberOfSlices = 4;
 pricePerSlice = 2500;
 int pizzaPack = numberOfInterestedPeople / numberOfSlices;
pizzaRemainder = numberOfInterestedPeople % numberOfSlices;

if(pizzaRemainder != 0){
 pizzaPack =  pizzaPack + 1;


}
int pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople;
int total = pizzaPack * pricePerSlice;
System.out.println("Number of boxes to buy = " + pizzaPack + " boxes ");
System.out.println("Number left over slices after serving = " + pizzaLeft + " slices");

System.out.println("Price  = " + total);
 

}
else{
System.out.println("invalid");
}

}

}


