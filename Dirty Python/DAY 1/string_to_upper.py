def string_to_upper(text):
	lower = "abcdefghijklmnopqrstuvwxyz"
	upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
	
	new = ""
	
	for character in text :
		if character in lower:
			index = lower.index(character)
			new = new + upper[index]
		else: 
			new = new + character 
	return new 
			
		
value = "Hello world"

print(string_to_upper(value))
		
