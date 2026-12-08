package org.example.StackAndQueue.Problems;

import java.util.Stack;

public class SumOfSubArrayMins {
    public static void main(String[] args) {
        int arr[] = {3, 1, 2, 5};

        brute(arr);
        better(arr);
        optimal(arr);
    }

    public static void brute(int arr[]){
        int n = arr.length;

        int sumOfMins = 0;
        for(int i = 0 ; i < n ; i++){
            for(int j = i ; j < n ; j ++){
                int min = Integer.MAX_VALUE;

                for(int k = i ; k <= j ; k++){
                   min = Math.min( min , arr[k] );
                }
                sumOfMins += min;
            }
        }

        System.out.println(sumOfMins);
    }

    public static void better(int arr[]){
        int n = arr.length;

        int minSums = 0;
        for(int i = 0 ; i < arr.length ; i++){
            int min = Integer.MAX_VALUE;

            for(int j = i ; j < n ; j++){
                min = Math.min(min , arr[j]);

                minSums += min;
            }
        }

        System.out.println(minSums);
    }

//  TC = O(N + N + N) = O(N)
//  SC = O(N + N + N) = O(N)
    public static void optimal(int arr[]){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        int PSE[] = new int[n];
        int NSE[] = new int[n];

        for(int i = 0 ; i < n ; i++){

            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }

            if(st.isEmpty()){
                PSE[i] = -1;
            }else{
                PSE[i] = st.peek();
            }
            st.push(i);
        }

        st.clear();

        for(int i = n -1 ; i >= 0 ; i--){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }

            if(st.isEmpty()){
                NSE[i] = n;
            }else{
                NSE[i] = st.peek();
            }
            st.push(i);
        }

        long minSum = 0;
        int mod = 1_000_000_007;

        for(int i = 0 ; i < arr.length ; i++){
            int left = i - PSE[i];
            int right = NSE[i] - i;

             long ans = (long) arr[i] * left * right;
             minSum = (minSum + ans)%mod;
        }

        System.out.println(minSum);
    }
}
