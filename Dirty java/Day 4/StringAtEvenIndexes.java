public class StringAtEvenIndexes{
public static void main(String[] args){
String cohort33 = "Ademola";
 int length = cohort33.length();
for(int index = 0; index < length; index++){
if(cohort33.charAt(index) % 2 == 0){

System.out.print(cohort33.charAt(index));
}


}

}
}
