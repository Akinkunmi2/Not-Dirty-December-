full_name = "my name is Akinkunmi omotayo"
string = ""
length = len(full_name)
words_greater_than_5 = 0
for  index in range(length):
	if(full_name[index] != " "):
		string = string + full_name[index]
		
		
	if(full_name[index] ==  " "):
		
		length_2 = len(string)
	
		
		
		if( length_2 > 5):
		
			words_greater_than_5 += 1
			string = ""
print("The number of words greater than  5 in " , full_name, " is " , words_greater_than_5)
	
