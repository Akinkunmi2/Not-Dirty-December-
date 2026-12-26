const prompt = require("prompt-sync")();
    const maggiMenu = ["And fufu with egusi", "Two gizdodo", "Three paty jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight piece of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"];

    const userNumber = ["First day", "Second day", "Third day", "Fourth day", "Fifth day", "Sixth day", "Seventh day", "Eight day", "Ninth day", "Tenth day", "Eleventh day", "Twelfth day"];
    let userChoice = Number(prompt("Enter a number between 1 and 12: "));
    
    
    
    
             
    
    for(let index = userChoice ; index > 0; index--){
       if(index == 1){
          console.log();
          console.log("On the "  + userNumber[0] + " of Christmas my maggi gave me: ");
          console.log("  " + "Fufu with egusi");

          break;
          
      }
else{

        console.log();

        

        console.log(" On the " + userNumber[index - 1 ] + " of Christmas  my maggi gave me: ");

      
      for(let  counter = index ; counter  > 0;  counter-- ){
        
          

          console.log("    "  + maggiMenu[counter - 1 ] );
         
          
        
        }
}
    
    

    }
        
      

    
    
      



    



