import java.util.Random;

public class RollingDice{
  public static void main(String[] args){
    Random randomNumbers = new Random();
  
    int[] storeDice =  new int[13];
    int sum = 0;
    for(int counter = 0; counter < 36000000; counter++){
      int firstDie=   1 + randomNumbers.nextInt(6);
       int secondDie =  1+ randomNumbers.nextInt(6);
         sum = firstDie + secondDie;
        storeDice[sum]++;
         


}
    for(int count = 2; count  < storeDice.length; count++){
       System.out.println( count + "  " + storeDice[count]);
      
   
}

         
      
      



}
}
