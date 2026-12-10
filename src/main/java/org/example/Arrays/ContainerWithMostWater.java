package org.example.Arrays;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int arr[] = {1,8,6,2,5,4,8,3,7};
        brute(arr);
    }

//  TC = O(n^2)
//  SC = O(1)
    public static void brute(int arr[]){
        int max = Integer.MIN_VALUE;

        for(int i = 0 ; i < arr.length ; i++){
            for(int j = i + 1 ; j < arr.length ; j++){
                int prod = Math.min(arr[i] , arr[j]) * (j - i);

                max = Math.max(max , prod);
            }
        }

        System.out.println("Container With Most Water " + max);
    }

//  TC = O(n)
//  SC = O(1)
    public static void optimal(int arr[]){
        int max = 0;

        int L = 0;
        int R = arr.length - 1;

        while (L < R){
            int prod = Math.min(arr[L] , arr[R]) * (R - L);

            max = Math.max(max , prod);
            if(arr[L] <= arr[R]){
                L++;
            }else {
                R--;
            }
        }

        System.out.println("Container With Most Water " + max);
    }
}
