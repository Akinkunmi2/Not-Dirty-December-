import java.util.Scanner;
public class MaggiChristmasMenu{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    String[] maggiMenu = {"And fufu with egusi", "Two gizdodo", "Three paty jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight piece of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"};

    String[]userNumber = {"First day", "Second day", "Third day", "Fourth day", "Fifth day", "Sixth day", "Seventh day", "Eight day", "Ninth day", "Tenth day", "Eleventh day", "Twelfth day"};
    System.out.print("Enter a number between 1 and 12: ");
    
    int userChoice = input.nextInt();
    
    
             
    
    for(int index = userChoice ; index > 0; index--){
       if(index == 1){
          System.out.println();
          System.out.println("On the "  + userNumber[0] + " of Christmas my maggi gave me: ");
          System.out.println("  " + "Fufu with egusi");

          break;
          
      }
else{

        System.out.println();

        

        System.out.println(" On the " + userNumber[index - 1 ] + " of Christmas  my maggi gave me: ");

      
      for(int counter = index ; counter  > 0;  counter-- ){
        
          

          System.out.println("    "  + maggiMenu[counter - 1 ] );
         
          
        
        }
}
    
    

    }
        
      }

    
    
      }



    



