import java.util.Scanner;
public class DinnerMenuLogistics{

public static int  logisticService(int successfulDelivery, int amountPerParcel){
int wages = 0;
if (successfulDelivery >= 70){
 wages = successfulDelivery * 500 +  5000;


}
else if(successfulDelivery >= 60  ){

wages = successfulDelivery * 250 + 5000;

}
else if(successfulDelivery >= 50 ){

wages = successfulDelivery * 200 + 5000;

}

else{
wages = successfulDelivery *  amountPerParcel + 5000;
}
return wages;

}


public static void main(String[] args){
Scanner input = new Scanner(System.in);
System.out.print("HOW many Successful Delivery did u make today: ");
int delivery = input.nextInt();


System.out.println(logisticService(delivery, 160));
}
}
