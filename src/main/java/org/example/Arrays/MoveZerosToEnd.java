package org.example.Arrays;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        int arr[] = {0, 1, 4, 0, 5, 2};

    }

//    TC = (n) for iteration
//    SC = O(n + n) = O(n)
    public static void bruteForce(int arr[]){
        List<Integer> zeros = new ArrayList<>();
        List<Integer> nonZeros = new ArrayList<>();

        for(int i : arr){
            if(i == 0){
                zeros.add(i);
            }else {
                nonZeros.add(i);
            }
        }

        nonZeros.addAll(zeros);

        // Copy elements back to an original array
        for (int i = 0; i < arr.length; i++) {
            arr[i] = nonZeros.get(i);
        }
    }

    public static void optimal(int arr[]){
        int i = 0;
        for(int j = 0 ; j < arr.length ; j++){
            if(arr[j] == 0){
                i = j;
                break;
            }
        }

        if(i == -1){
            System.out.println(Arrays.toString(arr));
            return;
        }

        for(int j = i + 1 ; j < arr.length ; j++){
            if(arr[j] != 0){
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
                i++;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
