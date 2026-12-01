package org.example.Arrays;

import java.util.Arrays;

public class Sort0s1s2s {
    public static void main(String[] args) {
        int arr[] = {1, 0, 2, 1, 0};

    }

//  TC = O(n*log(n))
//  SC = O(1)
    public static void brute(int arr[]){
        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr));
    }

//    TC = O(n + z + o + t) = O(n + n) = O(n)
//    SC = O(1)
    public static void better(int arr[]){
        int zeros = 0;
        int ones = 0;
        int twos = 0;

        for(int i : arr){
            if(i == 0){
                zeros++;
            } else if (i == 1) {
                ones++;
            }else {
                twos++;
            }
        }

        int ind = 0;
        int i = 0;
        while(i < zeros){
            arr[ind] = 0;
            ind++;
            i++;
        }

        i = 0;
        while (i < ones){
            arr[ind] = 1;
            ind++;
            i++;
        }

        i = 0;
        while (i < twos){
            arr[ind] = 2;
            ind++;
            i++;
        }
    }

//  Dutch National Flag Algorithm
//  TC = O(n)
//  SC = O(1)
    public static void optimal(int arr[]){
        int left = 0;
        int mid = 0;
        int right = arr.length - 1;

        while (mid <= right){
            if(arr[mid] == 1){
                mid++;
            }else if(arr[mid] == 0){
                int t = arr[mid];
                arr[mid] = arr[left];
                arr[left] = t;

                left++;
                mid++;
            }else {
                int t = arr[mid];
                arr[mid] = arr[right];
                arr[right] = t;

                right--;
            }
        }
    }
}
