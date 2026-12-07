let fullName = "my name is Akinkunmi omotayo";
let string = "";
let length = fullName.length;
let count = 0;
for (let index = 0; index < length; index++){
	if(fullName[index] != " "){
	string = string + fullName[index];
		
	}
	
		
		
	if(fullName[index] ==  " "){
		
		let length2 = string.length;
		if( length2 > 5){
		
			count += 1;
			string = "";
	}
		}
		
	
}

console.log("The number of words greater than  5 in " , fullName, " is " , count);
		
