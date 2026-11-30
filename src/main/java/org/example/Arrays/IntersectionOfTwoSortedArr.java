package org.example.Arrays;

import java.util.ArrayList;
import java.util.List;

public class IntersectionOfTwoSortedArr {
    public static void main(String[] args) {
        int arr1[] = {1, 2, 2, 3, 5};
        int arr2[] = {1, 2, 7};

    }

    public static void brute(int arr1[] , int arr2[]){
        List<Integer> list = new ArrayList<>();

        for(int i = 0 ; i < arr1.length ; i++){
            for (int j = i ; j < arr2.length ; j++){
                if(arr1[i] == arr2[j]){
                    list.add(arr1[i]);
                    break;
                }
            }
        }

        System.out.println(list);
    }
}
