package org.example.Arrays;

public class MaxConsecutiveOnes {
    public static void main(String[] args) {
        int arr[] = {1, 1, 0, 0, 1, 1, 1, 0};

    }

//    TC = O(n) and SC = O(1)
    public static void byLoop(int arr[]){
        int max = 0;
        int count = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == 1){
                count++;
            }else {
                max = Math.max(max , count);
                count = 0;
            }
        }

        max = Math.max(max , count);
        System.out.println(max);
    }
}
