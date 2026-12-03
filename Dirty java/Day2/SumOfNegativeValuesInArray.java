
public class SumOfNegativeValuesInArray{
public static int negativeValues(int[]numbers){
int sum = 0;
int length = numbers.length;
for(int index = 0; index <length; index ++){

if (numbers[index] < 0){
sum+= numbers[index];

}
}
return sum;
}
public static void main(String[] args){
int [] numbers = {28,-4,-3,-10,-1};
System.out.println("The sum of the nagative values in the Array is : " + negativeValues(numbers));

}
}
