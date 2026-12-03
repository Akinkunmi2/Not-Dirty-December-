const prompt = require("prompt-sync")();
let secretNumber = 154;

while(true){
	let numberGuess = prompt("Guess the correct number: ");
	
	 
	if(numberGuess == secretNumber){
		console.log("Correct! you win");
		break;
	}
	if(numberGuess < secretNumber){
		console.log("Too low");
	
		continue;
	}
	else{
		console.log("Too High");
		continue;
		}
}








