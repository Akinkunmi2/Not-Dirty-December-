public class WordCount{
public static void main(String[] args){
String words = "I am going to school";
int length = words.length();
 int count = 0;
 String wordContainer = "";
for(int index = 0; index < length; index++){
if(words.charAt(index) != 040){
wordContainer = wordContainer + words.charAt(index);
}
if(words.charAt(index)== 040){

int length2 = wordContainer.length();

if(length2 > 5){
count ++;



}



}


}
wordContainer = "";
System.out.println("The number of words in " + words + " is " + count);


}


}



