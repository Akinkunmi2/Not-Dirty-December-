public class Duplicate {
    public static String numberDuplicate(int[] number) {
        int length = number.length;
        String result = "";

        for (int index = 0; index < length; index++) {
            int count = 0;

            
            for (int index2 = 0; index2 < index; index2++) {
                if (number[index] == number[index2]) {
                    count++;
                }
            }

            if (count == 0) {
                result = result + number[index] + " ";
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] number = {1, 2, 3, 1};
        System.out.println(numberDuplicate(number)); 
    }
}
