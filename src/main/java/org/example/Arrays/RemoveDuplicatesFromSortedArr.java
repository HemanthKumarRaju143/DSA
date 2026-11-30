package org.example.Arrays;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromSortedArr {
    public static void main(String[] args) {
        int arr[] = {0, 0, 3, 3, 5, 6};

    }

//    Using Set
//    TC = O(n) adding ele to set
//    SC = O(n)
    public static void brute(int arr[]){
        Set<Integer> uniq = new HashSet<>();

        for(int i : arr){
            uniq.add(i);
        }

        System.out.println(uniq.size());
    }

//  TC = O(n)
//  SC = O(1)
    public static void optimal(int arr[]){
        int i = 0;
        for(int j = 1 ; j < arr.length ; j++){
            if(arr[i] != arr[j]){
                arr[++i] = arr[j];
            }
        }

        System.out.println(i);
    }
}
