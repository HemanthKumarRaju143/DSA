package org.example.Arrays;

public class LinearSearch {
    public static void main(String[] args) {
        int arr[] = {1 , 2 , 3 , 4 , 5};

        int target = 5;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == target){
                System.out.println("found");
                return;
            }
        }

        System.out.println("Not found");
    }
}
