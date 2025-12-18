package Generic;

public class Average {
    public static <T> double average(T[] array) {
        double sum = 0;
        for (int i = 0; i < array.length; i++) {
            double value = Double.valueOf(array[i] + "");
            sum += value;
        }
        return Math.round(sum / array.length * 100.00) / 100.00 ;
    }

    public static void main(String[] args) {
        Integer[] intArr = {1, 2, 5, 345, 13, 742};
        System.out.println("Average of intArr: " + average(intArr));

        Double[] doubleArr = {3.25, 5.25, 7.35, 169.4};
        System.out.println("Average of doubleArr: " + average(doubleArr));
    }
}
