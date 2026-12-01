const prompt = require("prompt-sync")();


let  userNumber = 0;
let space = "";

while (userNumber !=22){

userNumber = Number(prompt("Enter a number(1-15): ")) ;
 
 
 if (userNumber ==22){
 	break;
 }
 
 if (userNumber < 1 || userNumber >15){
 console.log("INVALID NUMBER!!!");
 }
 for(let count = 0 ; count < userNumber; count++){
space += "*";

 }
space += "\n";
  
 }
 console.log(space); 
 
  









