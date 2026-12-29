magi_menu = ["And fufu with egusi", "Two gizdodo", "Three party jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moi moi", "Eight piece of suya", "Nine pieces of akara", "Ten puff-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"]

user_number = ["First day", "Second day", "Third day", "Fourth day", "Fifth day", "Sixth day", "Seventh day", "Eight day", "Ninth day", "Tenth day", "Eleventh day", "Twelfth day"]
user_choice = int(input("Enter a number between 1 and 12: "))
count = user_choice
while(count > 0):
    if(count == 1):
        print()
        print("On the " , user_number[0] , " of Christmas my maggi gave to me: ")
        print("  " , "fufu with egusi")  
        break
    
    else:
        print()
        print("On the " , user_number[count - 1] , " of  Christmas my maggi gave to me: ")  
      
        counter = count
        while(counter > 0):
            print()
            print("  " , magi_menu[counter -1])
            counter -=1;
            
        count -=1;

        
    
    

   

    
    

    
        
      

    
    
      



    



