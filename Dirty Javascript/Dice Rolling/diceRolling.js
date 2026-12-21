function rollingDice(){
    let storeDice = new Array(13).fill(0);
    for(let counter = 0; counter < 36000000; counter++){
      let firstDie=   1 + Math.floor(Math.random() * (6));
       let secondDie =  1 +  Math.floor(Math.random() * (6));
        let  sum = firstDie + secondDie;
        storeDice[sum]++;
         


}
    for(let count = 2; count  < storeDice.length; count++){
       console.log( count + "  " + storeDice[count]);
      
  } 
}
rollingDice();

