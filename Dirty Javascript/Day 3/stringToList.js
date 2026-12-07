function stringToList(name){
	
	 let length = name.length;
	let wordContainer = "";
	const newList = new Array();
	for (let index = 0 ; index < length; index++){
		if (name.charAt(index) != " "){ 
			 wordContainer = wordContainer + name[index];
			}
		else {
				newList.push(wordContainer );
				wordContainer = "";
				}
		}
	if (wordContainer != "") {
		newList.push(wordContainer );
	}		
	return newList;	
}

console.log(stringToList("Jennis is a sport I enjoy playing"));






