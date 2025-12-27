package Mohan;

import java.util.Arrays;
import java.util.Scanner;

public class Interview {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the n value: ");
        int n = scan.nextInt();
        
        int[][] arr = new int[n][n];
        int num = 2; // start from first prime
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                while (!isPrime(num)) { // find next prime
                    num++;
                }
                arr[i][j] = num;
                num++;
            }
        }

        System.out.println(Arrays.deepToString(arr));
    }

    static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
