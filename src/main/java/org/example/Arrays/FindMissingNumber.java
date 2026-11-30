package org.example.Arrays;

import java.util.Arrays;

public class FindMissingNumber {
    public static void main(String[] args) {
        int arr[] = {0, 2, 3, 1, 4};

    }

//    TC = O(n*log(n) + n) = O(n*log(n))
//    SC = (log(n))
    public static void brute(int arr[]){
        Arrays.sort(arr);

        for(int i = 0 ; i < arr.length ; i++){
            if(i != arr[i]){
                System.out.println("Missing number " + i);
                return;
            }
        }

        System.out.println("Missing number " + arr.length);
    }

//    TC = O(n)
//    SC = O(1)
    public static void optimal(int arr[]){
        int n = arr.length;

        long expectedSum =(long) (n*(n + 1L))/2;
        long actualSum = 0;
        for(int i : arr){
            actualSum += i;
        }

        System.out.println(expectedSum - actualSum);
    }

//    TC = O(n)
//    SC = O(1)
    public static void optimal2(int arr[]){
        int xor = arr.length;
        for(int i = 0 ; i < arr.length ; i++){
            xor ^= arr[i] ^ i;
        }

        System.out.println(xor);
    }
}
