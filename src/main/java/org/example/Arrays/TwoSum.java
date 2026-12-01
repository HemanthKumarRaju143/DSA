package org.example.Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int arr[] = {1, 6, 2, 10, 3};
        int target = 7;
    }

//  TC = O(n*n)
//  SC = O(1)
    public static void brute(int arr[] , int target){
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j < arr.length ; j++){
                if(i == j){
                    continue;
                }

                if(arr[i] + arr[j] == target){
                    System.out.println("found " + i + " " + j);
                    return;
                }
            }
        }

        System.out.println("Not found " + -1 + " " + -1);
    }

//  using a map
//  TC = O(n)
//  SC = O(n)
    public static void optimal1(int arr[] , int target){
        Map<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < arr.length ; i++){
            if(map.containsKey(target - arr[i])){
                System.out.println("found " + map.get(target - arr[i]) + " " + i);
                return;
            }
            map.put(arr[i] , i);
        }

        System.out.println("Not found " + -1 + " " + -1);
    }

//  Sorting + two-pointers
//  TC = O(n*log(n) + n - 1) = O(n*log(n))
//  SC = O(1)
    public static void optimal2(int arr[] , int target){
        Arrays.sort(arr);

        int i = 0;
        int j = arr.length - 1;
        while (i < j){
            if(arr[i] + arr[j] == target){
                System.out.println("found " + i + " " + j);
                return;
            }else if(arr[i] + arr[j] > target){
                j--;
            }else {
                i++;
            }
        }

        System.out.println("Not found " + -1 + " " + -1);
    }
}
