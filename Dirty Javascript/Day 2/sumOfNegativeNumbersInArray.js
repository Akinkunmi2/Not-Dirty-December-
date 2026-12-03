
function sumOfNegativeValues(numbers){
let sum = 0;
let length = numbers.length;
for(let index = 0; index <length; index ++){

if (numbers[index] < 0){
sum+= numbers[index];

}
}
return sum;
}

const  numbers = [22,-4,-3,-10,-1];
console.log("The sum of the negative values  in the Array is : " + sumOfNegativeValues(numbers));


