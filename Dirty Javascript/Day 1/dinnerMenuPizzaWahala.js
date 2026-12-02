const prompt = require("prompt-sync")();
let numberOfInterestedPeople = Number(prompt("How many Number of people is interested in eating pizza = "));

let pizzaType = prompt(("pizza type: "));

pizzaType = pizzaType.toLowerCase();

let pizzaRemainder = 0;
let numberOfSlices = 0;
let  pricePerSlice = 0;
let pizzaPack = 0;
let total = 0;
let pizzaLeft = 0;
if(pizzaType == "odogwu"){
 numberOfSlices = 12;
 pricePerSlice = 5200;
 pizzaPack = Math.floor(numberOfInterestedPeople / numberOfSlices);
pizzaRemainder = numberOfInterestedPeople % 12;

if(pizzaRemainder != 0){
 pizzaPack =  pizzaPack + 1;


}
 pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople;
  total = pizzaPack * pricePerSlice;
console.log("Number of boxes to buy = " + pizzaPack + " boxes ");
console.log("Number left over slices after serving = " + pizzaLeft + " slices");

console.log("Price  = " + total);
 
}
 else if(pizzaType == "big boys"){
 numberOfSlices = 8;
 pricePerSlice = 4000;
  pizzaPack = Math.floor(numberOfInterestedPeople / numberOfSlices);
pizzaRemainder = numberOfInterestedPeople % numberOfSlices;

if(pizzaRemainder != 0){
 pizzaPack =  pizzaPack + 1;


}
 pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople;
 total = pizzaPack * pricePerSlice;
console.log("Number of boxes to buy = " + pizzaPack + " boxes ");
console.log("Number left over slices after serving = " + pizzaLeft + " slices");

console.log("Price  = " + total);
 

}
 else if(pizzaType == "small money"){
 numberOfSlices = 6;
 pricePerSlice = 2900;
  pizzaPack = Math.floor(numberOfInterestedPeople / numberOfSlices);
pizzaRemainder = numberOfInterestedPeople % numberOfSlices;

if(pizzaRemainder != 0){
 pizzaPack =  pizzaPack + 1;


}
 pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople;
 total = pizzaPack * pricePerSlice;
console.log("Number of boxes to buy = " + pizzaPack + " boxes ");
console.log("Number left over slices after serving = " + pizzaLeft + " slices");

console.log("Price  = " + total);
 

}
 else if(pizzaType == "sapa size"){
 numberOfSlices = 4;
 pricePerSlice = 2500;
 pizzaPack = Math.floor(numberOfInterestedPeople / numberOfSlices);
pizzaRemainder = numberOfInterestedPeople % numberOfSlices;

if(pizzaRemainder != 0){
 pizzaPack =  pizzaPack + 1;


}
pizzaLeft = pizzaPack * numberOfSlices - numberOfInterestedPeople;
total = pizzaPack * pricePerSlice;
console.log("Number of boxes to buy = " + pizzaPack + " boxes ");
console.log("Number left over slices after serving = " + pizzaLeft + " slices");

console.log("Price  = " + total);
 

}
else{
console.log("invalid");
}






