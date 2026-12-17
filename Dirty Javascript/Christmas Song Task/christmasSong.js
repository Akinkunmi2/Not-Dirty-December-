
const prompt = require("prompt-sync")();
function twelveDaysOfChristmas(days){
let lyrics = "";
switch(days){
    case 1:
      lyrics = `
      On the first day of Christmas
      My true love gave to me
      A partridge in a pear tree
      `;
      break;
    case 2: 
      lyrics = `
      On the second day of Christmas 
      My true love gave to me
      Two turtle doves
      And a partridge in pear tree
      `;
      break;
    case 3:
      lyrics = `
      On the third day of Christmas
      My true love gave to me
      Three French hens
      Two turtle doves
      And a partridge in a pear tree(how wonderful) 
      `;
      break;
    case 4:
      lyrics = `
      On the fourth day of Christmas
      My True love gave to me
      Four calling birds
      Three French hens
      Two turtle doves
      And a partridge in a pear tree
      `;
      break;
    case 5:
      lyrics = `
      On the fifth day of Christmas
      My true love gave to me
      Five calling rings
      Four calling birds
      Three French hens
      Two turtle doves
      And a partridge in a pear tree(fantastic)
      `;
      break;
    case 6:
      lyrics = `
      On the sixth day of Christmas
      My true love gave to me
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree
      `;
      break;
      case 7:
      lyrics = `
      On the seventh day of Christmas
      My true love gave to me
      Seven swans a-swimming
      Six geese a-laying
      Five golden rings
      Four calling birds
      Three french hens
      Two turtle doves
      And a partridge in a pear tree
      `;
      break;
      case 8:
      lyrics = `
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
      `;
      break;
      case 9:
      lyrics = `
      On the nleth day of Christmas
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
      `;
      break;
      case 10:
      lyrics = `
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
      `;
      break;
      case 11: 
      lyrics = `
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
      `;
      break;
      case 12: 
      lyrics = `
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
      `;
      break;
    }
return lyrics;


}

let dayChoosen = Number(prompt("choose a day (1-12): "));

let elements = [12];
let length = elements.length;

for(let index = 0; index < length; index++){
elements[index] = twelveDaysOfChristmas(index + 1);





}
if(dayChoosen >= 1 && dayChoosen <= 12 ){
   let index2 = 1;
for(; index2 <= dayChoosen; index2 ++){
    console.log(twelveDaysOfChristmas(index2 ));
    console.log();
}
    



console.log("---------- Remainder -----------");


for(let index3 = dayChoosen + 1; index3 <= 12; index3 ++){
  

  console.log(twelveDaysOfChristmas(index3));
  



}



    
  }
else{

    console.log("INVALID.Choose a valid day");
  }
  




