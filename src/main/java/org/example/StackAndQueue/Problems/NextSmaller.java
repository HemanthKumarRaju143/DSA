package org.example.StackAndQueue.Problems;

import java.util.Arrays;
import java.util.Stack;

public class NextSmaller {
    public static void main(String[] args) {
        int arr[] = {4, 8, 5, 2, 25};

       brute(arr.clone());
       optimal(arr.clone());
    }

    public static void brute(int arr[]){
        int n = arr.length;
        for(int i = 0 ; i < n ; i++){
            boolean found = false;
            for(int j = i + 1 ; j < n ; j++){
                if(arr[i] > arr[j]){
                    arr[i] = arr[j];
                    found = true;
                    break;
                }
            }

            if(found == false){
                arr[i] = -1;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

//  TC = O(N + N + K) = O(N)
//  SC = O(N)
    public static void optimal(int arr[]){
        int n = arr.length;

        Stack<Integer> st = new Stack<>();

        for(int i = n - 1 ; i >= 0 ; i--){
            int ele = arr[i];

            while(!st.isEmpty() && ele <= st.peek()){
                st.pop();
            }

            if(st.isEmpty()){
                arr[i] = -1;
            }else{
                arr[i] = st.peek();
            }

            st.push(ele);
        }

        System.out.println(Arrays.toString(arr));
    }
}
