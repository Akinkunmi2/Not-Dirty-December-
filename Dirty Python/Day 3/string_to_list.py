def string_to_list(name):
	new_list = []
	word_container= ""
	for letters in name:
		if letters != " ":  
			word_container = word_container + letters
		elif word_container != "":
				new_list.append(word_container)
				word_container = ""
	if word_container != "" : 
		new_list.append(word_container)
				
			
	return new_list

print(string_to_list(name = " Tennis  is a sport I enjoy playing"))






