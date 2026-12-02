package org.example.Arrays;

public class KandensAlgo {
    public static void main(String[] args) {
        int arr[] = {2, 3, 5, -2, 7, -4};

    }

//  TC = O(n*n)
//  SC = O(1)
    public static void brute(int arr[]){
        int n = arr.length;

        int max = Integer.MIN_VALUE;

        int sum = 0;
        for(int i = 0 ; i < n ; i++){
            sum = 0;
            for(int j = i ; j < n ; j++){
                sum += arr[j];

                max = Math.max(max , sum);
            }
        }

        System.out.println("Max subArr " + max);
    }

//  TC = O(n)
//  SC = O(1)
    public static void optimal(int arr[]){
        int max = Integer.MIN_VALUE;

        int sum = 0;
        int i = 0;
        while(i < arr.length){
            sum += arr[i];

            max = Math.max(max , sum);

            if(sum < 0){
                sum = 0;
            }

            i++;
        }

        System.out.println("Max subArr " + max);
    }
}
