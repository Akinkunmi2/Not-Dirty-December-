const prompt = require("prompt-sync")();
let userNumber = Number(prompt("What number are u searching for in the array(1-9): "));


let numbers = [1,2,3,4,5,6,7,8,9];
let length = numbers.length;
for(let index = 0; index < length; index++){
if(userNumber == numbers[index]){
console.log("The index of " + userNumber + " in the array is " + index);
return;


}

}

console.log(-1);













