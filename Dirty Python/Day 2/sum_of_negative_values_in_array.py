
def sum_of_negative_values_in_array(numbers):
	sum = 0
	length = len(numbers)
	for index in range(length):

		if (numbers[index] < 0):
			sum+= numbers[index]



	return sum;


numbers = [22,-4,-3,-10,-1]
print("The sum of the negative values  in the Array is : " , sum_of_negative_values_in_array(numbers))


