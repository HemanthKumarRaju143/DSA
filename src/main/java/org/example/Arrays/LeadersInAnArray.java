package org.example.Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInAnArray {
    public static void main(String[] args) {
        int arr[] = {1, 2, 5, 3, 1, 2};


    }

//    using loops
//    TC = O(n*n) and SC = O(n) n = for ArrayList
    public static void brute(int arr[]){
        List<Integer> list = new ArrayList<>();

        for(int i = 0 ; i < arr.length ; i++){
            boolean found = true;
            for(int j = i + 1 ; j < arr.length ; j++){
                if(arr[i] < arr[j]){
                    found = false;
                    break;
                }
            }
            if(found){
               list.add(arr[i]);
            }
        }

        System.out.println(list);
    }

//  TC = O(n + n) n for traversing and n for reversing
//  SC = O(n) for list
    public static void optimal(int arr[]){
        List<Integer> ans = new ArrayList<>();
        ans.add(arr[arr.length - 1]);

        int max = arr[arr.length - 1];
        for(int i = arr.length - 2 ; i >= 0 ; i--){
            if(arr[i] > max){
                ans.add(arr[i]);
                max = arr[i];
            }
        }

        Collections.reverse(ans);
        System.out.println(ans);
    }
}
