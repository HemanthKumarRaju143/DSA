package org.example.StackAndQueue.MediumProb;

import java.util.Arrays;

public class TrappingRainwater {
    public static void main(String[] args) {
       int arr[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
       optimal(arr);
       optimal2(arr);
    }

//  Monotonic Stack
//  TC = O(n + n + n) = O(n)
//  SC = O(n + n) = O(n)
    public static void optimal(int arr[]){
        int n = arr.length;

        int prefixMax[] = new int[n];
        int suffixMax[] = new int[n];

        int max = Integer.MIN_VALUE;

        for(int i = 0 ; i < arr.length ; i++){
          max = Math.max(max , arr[i]);

          prefixMax[i] = max;
        }

        max = Integer.MIN_VALUE;
        for(int i = n - 1 ; i >= 0 ; i--){
            max = Math.max(max , arr[i]);

            suffixMax[i] = max;
        }

        int totalWater = 0;
        for(int i = 0 ; i < arr.length ; i++){
           int ans = Math.min(prefixMax[i] , suffixMax[i]) - arr[i];
           totalWater += ans;
        }

        System.out.println(totalWater);
    }

//  Two pointers
//  TC = O(n)
//  SC = O(1)
    public static void optimal2(int arr[]){
        int n = arr.length - 1;

        int total = 0;

        int leftMax = Integer.MIN_VALUE;
        int rightMax = Integer.MIN_VALUE;

        int i = 0 ;
        int j = n - 1;
        while(i <= j){
            leftMax = Math.max(leftMax , arr[i]);
            rightMax = Math.max(rightMax , arr[j]);

            if(leftMax <= rightMax){
                total += leftMax - arr[i];
                i++;
            }else {
                total += rightMax - arr[j];
                j--;
            }
        }

        System.out.println(total);
    }
}
