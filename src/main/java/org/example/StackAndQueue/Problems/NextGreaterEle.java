package org.example.StackAndQueue.Problems;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterEle {
    public static void main(String[] args) {
        int arr[] = {6, 8, 0, 1, 3};

        optimal(arr);
    }

    public static void brute(int arr[]){
        int n = arr.length;
        for(int i = 0 ; i < arr.length ; i++){
            boolean found = false;
            for(int j = i + 1 ; j < arr.length ; j++){
                if(arr[i] < arr[j]){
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

    public static void optimal(int arr[]){
        Stack<Integer> st = new Stack<>();

        st.push(arr[arr.length - 1]);
        arr[arr.length - 1] = -1;

        for(int i = arr.length - 2 ; i >= 0 ; i--){
            int ele = arr[i]; // Save original value before overwriting arr[i]

            if(st.peek() > ele){
                arr[i] = st.peek();
                st.push(ele);
            }else{
                while(!st.isEmpty() && st.peek() <= ele){
                    st.pop();
                }

                if(st.isEmpty()){
                    arr[i] = -1;
                }else{
                    arr[i] = st.peek();
                }
                st.push(ele); // Push original value (e.g., 8), not -1!
            }
        }

        System.out.println(Arrays.toString(arr)); // Output: [8, -1, 1, 3, -1]
    }
}