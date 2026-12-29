import java.util.Scanner;
public class TicTacToe{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    String[][] numbers = {{"1","2","3"}, {"4","5","6"},  {"7","8","9"}};
   int runs = 0;
  
    for(int index = 1; index <= 9; index++){
      System.out.print(index + "      ");
      if(index % 3 == 0){
        System.out.println( " \n "+ "---|-----|--------");
        }
      }

while(runs < 9){    
System.out.print("Player X Choose a number from 1 to 9: ");
int playerX = input.nextInt();


     while( playerX < 1 || playerX > 9 
   || numbers[(playerX - 1) / 3][(playerX -1) % 3].equals("X")
  || numbers[(playerX -1) /3][(playerX -1) % 3].equals("O")){

  System.out.println("Position already taken! Choose a new position");
  playerX = input.nextInt();
}





    for(int row = 0; row < numbers.length ; row++){
      for(int column = 0; column < numbers[row].length; column++){
        
      if ( row * 3 + column + 1 == playerX){
        
        numbers[row][column]= "X";
       

      }

      
      System.out.print(numbers[row][column] + "     ");


       
          
      }
    System.out.println("\n" + "---|-----|--------" );
        

    }

    if( (numbers[0][0] + numbers[0][1] + numbers[0][2]).equals("XXX")
        || (numbers[1][0] + numbers[1][1] + numbers[1][2]).equals("XXX")
        ||  (numbers[2][0] + numbers[2][1] + numbers[2][2]).equals("XXX")
        ||  (numbers[0][0] + numbers[1][0] + numbers[2][0]).equals("XXX")
        ||  (numbers[0][1] + numbers[1][1] + numbers[2][1]).equals("XXX")
        ||  (numbers[0][2] + numbers[1][2] + numbers[2][2]).equals("XXX")
        ||  (numbers[0][0] + numbers[1][1] + numbers[2][2]).equals("XXX")
        ||  (numbers[0][2] + numbers[1][1] + numbers[2][0]).equals("XXX")

        ){

            System.out.print("PlayerX wins");
            return;

    }
    runs++;
    if(runs == 9){
      break;

    }

           
             

          System.out.print("Player Y Choose a number from 1 to 9: ");
        int playerY = input.nextInt();
          while( playerY < 1 || playerY > 9
 || numbers[(playerY - 1) / 3][(playerY -1) % 3].equals("X")
  || numbers[(playerY -1) /3][(playerY -1) % 3].equals("O")){

  System.out.println("Position already taken! Choose a new position");
  playerY = input.nextInt();
}

        

        for(int playerYRow = 0; playerYRow < numbers.length ; playerYRow++){
          for(int playerYColumn = 0; playerYColumn < numbers[playerYRow].length; playerYColumn++){
          if (playerYRow* 3 + playerYColumn + 1 == playerY){
            numbers[playerYRow][playerYColumn] = "O";
            

      }

      System.out.print(numbers[playerYRow][playerYColumn] + "    ");
         }
         System.out.println("\n" + "-----|-----|--------" );
         }
          if( (numbers[0][0] + numbers[0][1] + numbers[0][2]).equals("OOO")
        || (numbers[1][0] + numbers[1][1] + numbers[1][2]).equals("OOO")
        ||  (numbers[2][0] + numbers[2][1] + numbers[2][2]).equals("OOO")
        ||  (numbers[0][0] + numbers[1][0] + numbers[2][0]).equals("OOO")
        ||  (numbers[0][1] + numbers[1][1] + numbers[2][1]).equals("OOO")
        ||  (numbers[0][2] + numbers[1][2] + numbers[2][2]).equals("OOO")
        ||  (numbers[0][0] + numbers[1][1] + numbers[2][2]).equals("OOO")
        ||  (numbers[0][2] + numbers[1][1] + numbers[2][0]).equals("OOO")

        ){

            System.out.println("PlayerY wins");
            return;

    }
      runs++;
           
        }
         System.out.println("It's a tie");

      
    }
  } 




  

