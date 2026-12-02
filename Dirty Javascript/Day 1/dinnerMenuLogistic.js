const prompt = require("prompt-sync")();
function logisticService(successfulDelivery,   amountPerParcel){
let wages = 0;


if (successfulDelivery >= 70){
 wages = successfulDelivery * 500 +  5000;


}
else if(successfulDelivery >= 60 ){

wages = successfulDelivery * 250 + 5000;

}
else if(successfulDelivery >= 50 ){

wages = successfulDelivery * 200 + 5000;

}

else{
wages = successfulDelivery *  amountPerParcel + 5000;
}
return wages;

}



let delivery = Number(prompt("HOW many Successful Delivery did u make today: "));



console.log(logisticService(delivery, 160));


