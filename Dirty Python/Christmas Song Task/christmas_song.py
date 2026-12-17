
   
def twelve_days_of_christmas(days):
    lyrics = ""
    match(days):
        case 1:
          lyrics = """
          On the first day of Christmas
          My true love gave to me
          A partridge in a pear tree
          """
          
        case 2: 
          lyrics = """
          On the second day of Christmas 
          My true love gave to me
          Two turtle doves
          And a partridge in pear tree
          """
          
        case 3:
          lyrics = """
          On the third day of Christmas
          My true love gave to me
          Three French hens
          Two turtle doves
          And a partridge in a pear tree(how wonderful) 
          """
          
        case 4:
          lyrics = """
          On the fourth day of Christmas
          My True love gave to me
          Four calling birds
          Three French hens
          Two turtle doves
          And a partridge in a pear tree
          """
          
        case 5:
          lyrics = """
          On the fifth day of Christmas
          My true love gave to me
          Five calling rings
          Four calling birds
          Three French hens
          Two turtle doves
          And a partridge in a pear tree(fantastic)
          """
          
        case 6:
          lyrics = """
          On the sixth day of Christmas
          My true love gave to me
          Six geese a-laying
          Five golden rings
          Four calling birds
          Three french hens
          Two turtle doves
          And a partridge in a pear tree
          """
        case 7:
          lyrics = """
          On the seventh day of Christmas
          My true love gave to me
          Seven swans a-swimming
          Six geese a-laying
          Five golden rings
          Four calling birds
          Three french hens
          Two turtle doves
          And a partridge in a pear tree
          """
        case 8:
          lyrics = """
          On the eighth day of Christmas
          My true love gave to me
          Eight maids a-milking
          Seven swans a-swimming
          Six geese a-laying
          Five golden rings
          Four calling birds
          Three french hens
          Two turtle doves
          And a partridge in a pear tree(beautiful)
          """
        case 9:
          lyrics = """
          On the ninth day of Christmas
          My true love gave to me
          Nine ladies dancing
          Eight maids a-milking
          Seven swans a-swimming
          Six geese a-laying
          Five golden rings
          Four calling birds
          Three french hens
          Two turtle doves
          And a partridge in a pear tree
          """
        case 10:
          lyrics = """
          On the tenth day of Christmas
          My true love gave to me
          Ten lords a-leaping
          Nine ladies dancing
          Eight maids a-milking
          Seven swans a-swimming
          Six geese a-laying
          Five golden rings
          Four calling birds
          Three french hens
          Two turtle doves
          And a partridge in a pear tree
          """
        case 11: 
          lyrics = """
          On the eleventh day of Christmas
          My true love gave to me
          Eleven pipers piping
          Ten lords a-leaping
          Nine ladies dancing
          Eight maids a-milking
          Seven swans a-swimming
          Six geese a-laying
          Five golden rings
          Four calling birds
          Three french hens
          Two turtle doves
          And a partridge in a pear tree
          """
        case 12: 
          lyrics = """
          On the twelfth day of Christmas
          My true love gave to me
          Twelve drummers drumming
          Eleven pipers piping
          Ten lords a-leaping
          Nine ladies dancing
          Eight maids a-milking
          Seven swans a-swimming
          Six geese a-laying
          Five golden rings
          Four calling birds
          Three french hens
          Two turtle doves
          And a partridge in a pear tree
          """
          
        
    return lyrics




day_choosen = int(input("choose a day (1-12): "))

elements = [12]
length = len(elements)
for index in range(length):

    elements[index] = twelve_days_of_christmas(index + 1)






if(day_choosen >= 1 and  day_choosen <= 12 ):
    index2 = 1
    while( index2 <= day_choosen ):
        print(twelve_days_of_christmas(index2 ))
        index2 += 1
    print()

    



   
    index3 = day_choosen + 1
    print("---------- Remainder -----------")

    while( index3 <= 12 ):
        print(twelve_days_of_christmas(index3))
        index3 += 1
    
else:
    print("INVALID.Choose a valid day")
      
      




