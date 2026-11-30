package org.example.Arrays;

import java.util.Arrays;

public class SecondLargestNumber {
    public static void main(String[] args) {
        int arr[] = {8, 8, 7, 6, 5};


    }

//    TC = O(n + n*log(n)) , n for traversing and n*log(n) for sorting
//    SC = O(log(n)) for stack
    public static void bySorting(int arr[]){
        Arrays.sort(arr);

        int max = arr[arr.length - 1];
        int smax = -1;
        for(int i = arr.length - 2 ; i >= 0 ; i--){
            if(max > arr[i]){
                smax = arr[i];
                break;
            }
        }

        System.out.println("smax is : " + smax);
    }

//    TC = O(n) and SC = O(1)
    public static void byForLoop(int arr[]){
        int max = arr[0];
        int smax = Integer.MIN_VALUE;

        for(int i = 1 ; i < arr.length ; i++){
            if(max > arr[i]){
                smax = max;
                max = arr[i];
            }else if(max > arr[i] && smax < arr[i]){
                smax = arr[i];
            }
        }

        System.out.println("smax is : " + smax);
    }
}
