import random

def rolling_dice():
    store_dice = [0] * 13
    for counter in range(36000000):
        first_die =  random.randint(1,6)
        second_die = random.randint(1,6)
        sum = first_die + second_die
        store_dice[sum]  += 1
    for count in range(2, len(store_dice)):
        print( count , "  " , store_dice[count])
      
   

rolling_dice()
