import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");

        int[] weight = new int[3];
        weight[0] = 1;
        weight[1] = 2;
        weight[2] = 3;
        System.out.println(weight[0]);
        System.out.println(weight[1]);
        System.out.println(weight[2]);

        double[] weight2 = {1.57, 7.654, 9.986};
        System.out.println(weight2[0]);
        System.out.println(weight2[1]);
        System.out.println(weight2[2]);


        int[] start = new int[10];
        start[0] = 5;
        start[1] = 10;
        start[2] = 25;
        start[3] = 50;
        System.out.println(start[1]);


        System.out.println("Задача 2");
        int[] news = new int[10];
        for (int i = 0; i < 10; i++) {
            System.out.print(news[i]);
            if (i != news.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Задача 3");
        int[] array1 = {1, 2, 3};
        for (int i = 2; i >= 0; i--) {
            System.out.print(array1[i]);
            if (i != 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
        double[] array2 = {1.57, 7.654, 9.986};
        for (int i = 2; i >= 0; i--) {
            System.out.print(array2[i]);
            if(i != 0) {
                System.out.print(", ");
            }
        }

        System.out.println();
        System.out.println("Задача 4");

        int [] arr = {1, 2, 3, 4 ,5, 6, 7, 8, 9, 10};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                arr[i] = arr[i] + 1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}