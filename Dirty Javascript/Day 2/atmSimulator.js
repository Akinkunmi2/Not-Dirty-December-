const prompt = require("prompt-sync")();
let balance = 1000;

while (true){
console.log(`
===== ATM OPTIONS =======
1. deposit
2. withdraw
3. checkbalance
0. exit

`);
let option = Number(prompt("Enter option(0-3): "));


switch(option){
case 1:
let deposit = Number(prompt("Enter amount to deposit: "));
balance = balance + deposit;
console.log("Your new balance is " + balance);
break;
case 2:
let withdraw = prompt("Enter amount to withdraw: "); 

if(withdraw > balance){

console.log("Insufficient fund");
}
else{
balance = balance - withdraw ;

console.log("Your balance is " + balance);
}

break;
case 3:
console.log(" Your Balance is " + balance);
break;
case 0:
 
 return;
default:
console.log("invalid option");
}
}









