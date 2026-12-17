
import java.util.Scanner;
public class ChristmasSong{
public static String twelveDaysOfChristmas(int days){
String lyrics = "";
switch(days){
    case 1:
      lyrics = """
      On the first day of Christmas
      My true love gave to me
      A partridge in a pear tree
      """;
      break;
    case 2: 
      lyrics = """
      On the second day of Christmas 
      My true love gave to me
      Two turtle doves
      And a partridge in pear tree
      """;
      break;
    case 3:
      lyrics = """
      On the third day of Christmas
      My true love gave to me
      Three French hens
      Two turtle doves
      And a partridge in a pear tree(how wonderful) 
      """;
      break;
    case 4:
      lyrics = """
      On the fourth day of Christmas
      My True love gave to me
      Four calling birds
      Three French hens
      Two turtle doves
      And a partridge in a pear tree
      """;
      break;
    case 5:
      lyrics = """
      On the fifth day of Christmas
      My true love gave to me
      Five calling rings
      Four calling birds
      Three French hens
      Two turtle doves
      And a partridge in a pear tree(fantastic)
      """;
      break;
    case 6:
      lyrics = """
      On the sixth day of Christmas
      My true love gave to me
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree
      """;
      break;
      case 7:
      lyrics = """
      On the seventh day of Christmas
      My true love gave to me
      Seven swans a-swimming
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree
      """;
      break;
      case 8:
      lyrics = """
      On the eighth day of Christmas
      My true love gave to me
      Eight maids a-milking
      Seven swans a-swimming
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree(beautiful)
      """;
      break;
      case 9:
      lyrics = """
      On the ninth day of Christmas
      My true love gave to me
      Nine ladies dancing
      Eight maids a-milking
      Seven swans a-swimming
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree
      """;
      break;
      case 10:
      lyrics = """
      On the tenth day of Christmas
      My true love gave to me
      Ten lords a-leaping
      Nine ladies dancing
      Eight maids a-milking
      Seven swans a-swimming
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree
      """;
      break;
      case 11: 
      lyrics = """
      On the eleventh day of Christmas
      My true love gave to me
      Eleven pipers piping
      Ten lords a-leaping
      Nine ladies dancing
      Eight maids a-milking
      Seven swans a-swimming
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree
      """;
      break;
      case 12: 
      lyrics = """
      On the twelfth day of Christmas
      My true love gave to me
      Twelve drummers drumming
      Eleven pipers piping
      Ten lords a-leaping
      Nine ladies dancing
      Eight maids a-milking
      Seven swans a-swimming
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree
      """;
      break;
    }
return lyrics;


}
public static void main(String[] args){
Scanner input = new Scanner(System.in);

System.out.print("choose a day (1-12): ");
int dayChoosen = input.nextInt();
String[] elements = new String[12];
int length = elements.length;

for(int index = 0; index < length; index++){
elements[index] = twelveDaysOfChristmas(index + 1);





}
if(dayChoosen >= 1 && dayChoosen <= 12 ){
   int index2 = 1;
for(; index2 <= dayChoosen; index2 ++){
    System.out.print(twelveDaysOfChristmas(index2 ));
    System.out.println();
}
    



System.out.println("---------- Remainder -----------");


for(int index3 = dayChoosen + 1; index3 <= 12; index3 ++){
  

  System.out.println(twelveDaysOfChristmas(index3));
  



}



    
  }
else{

    System.out.print("INVALID.Choose a valid day");
  }
  
}

}

