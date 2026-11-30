package org.example.Arrays;

import java.util.Arrays;

public class LargestEle {
    public static void main(String[] args) {
        int arr[] = {3 , 3 , 6 , 1};
        bySorting(arr);
    }

//    TC = O(n*log(n)) why log because for merge algo uses divide and conquer
    public static void bySorting(int arr[]){
        Arrays.sort(arr);

        System.out.println("larget ele : " + arr[arr.length - 1]);
    }

//    TC :- O(n) we are just using one simple loop
    public static void usingLoop(int arr[]){
        int max = Integer.MIN_VALUE;
        for(int i : arr){
            max = Math.max(max , i);
        }

    }
}
