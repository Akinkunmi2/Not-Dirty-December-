import java.util.Arrays;
public class ReverseArray{
public static String[] reversingArray(String[] names){

 int length = names.length;
for (int index = length - 1; index < length; index--){


}
return names;


}





public static void main(String[] args){
String[] names = {"Ademola", "Bimbo", "Kikelemo"};
System.out.print(Arrays.toString(reversingArray(names)));
}
}

