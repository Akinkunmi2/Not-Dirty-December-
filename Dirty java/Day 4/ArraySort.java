import java.util.Arrays;
public class ArraySort{
public static int[] sortingArray(int[] numbers, int[] numbers2){

int length1 = numbers.length;
int length2 = numbers2.length;
int sumOfLength = length1 + length2;
int[] newArray = new int[sumOfLength];
for(int index = 0; index < length1; index++){
newArray[index] = numbers[index]; 
} 
for( int  index2 = 0; index2 < length2; index2++){

newArray[length1 + index2] = numbers2[index2];


}

for(int index3 = 0; index3 < sumOfLength; index3++){

for (int index4 = index3 + 1 ; index4 < sumOfLength; index4++){
if(newArray[index3] > newArray[index4]){
int temp = newArray[index3];
newArray[index3] = newArray[index4];
newArray[index4] = temp;

}


}
}

return newArray;

}

public static void main(String[] args){
int[] numbers = {1,2,8,4};
int[] numbers2 = {7,9,15,10};

System.out.println(Arrays.toString(sortingArray(numbers, numbers2)));
}
}
