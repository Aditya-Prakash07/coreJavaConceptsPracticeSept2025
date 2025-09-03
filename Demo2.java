import java.util.*;
class Calc{
   public int add(int a, int b) {
        return a + b;
    }
}
public class Demo2 {
    public static void main(String[] args) {
        // int num1 = 50;
        // int num2 = 10;
        // Calc calc = new Calc();

        // int sum = calc.add(num1, num2);
        // System.out.println("Sum: " + sum);


        int[][] array = new int[5][6];
        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                array[i][j] = (int)(Math.random() * 10);
            }
        }

        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }

        int[][] jaggedArray = new int[3][];
        jaggedArray[0] = new int[2];
        jaggedArray[1] = new int[4];
        jaggedArray[2] = new int[3];

        for(int i = 0; i < jaggedArray.length; i++) {
            for(int j = 0; j < jaggedArray[i].length; j++) {
                jaggedArray[i][j] = (int)(Math.random() * 10);
            }
        }

        for(int i = 0; i < jaggedArray.length; i++) {
            for(int j = 0; j < jaggedArray[i].length; j++) {
                System.out.print(jaggedArray[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Printing using enhanced for loop:");
        for(int[] row : jaggedArray) {
            for(int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
