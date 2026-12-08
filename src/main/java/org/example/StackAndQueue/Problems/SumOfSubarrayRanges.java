package org.example.StackAndQueue.Problems;

import java.util.Stack;

public class SumOfSubarrayRanges {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3};
        optimal(arr);
    }

//  TC = O(N * N * N) = O(N³)
//  SC = O(1)
    public static void brute(int arr[]){

        int n = arr.length;
        long sum = 0;

        for(int i = 0; i < n; i++){

            for(int j = i; j < n; j++){

                int min = Integer.MAX_VALUE;
                int max = Integer.MIN_VALUE;

                for(int k = i; k <= j; k++){

                    min = Math.min(min, arr[k]);
                    max = Math.max(max, arr[k]);
                }

                sum += (long) max - min;
            }
        }

        System.out.println(sum);
    }

    public static void optimal(int arr[]){

        int n = arr.length;

        Stack<Integer> st = new Stack<>();

        int PSE[] = new int[n];
        int NSE[] = new int[n];

        int PGE[] = new int[n];
        int NGE[] = new int[n];

        // STEP 1: Previous Strictly Smaller Element

        for(int i = 0; i < n; i++){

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

        // STEP 2: Next Smaller or Equal Element

        for(int i = n - 1; i >= 0; i--){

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

        st.clear();

        // STEP 3: Previous Strictly Greater Element

        for(int i = 0; i < n; i++){

            while(!st.isEmpty() && arr[st.peek()] <= arr[i]){
                st.pop();
            }

            if(st.isEmpty()){
                PGE[i] = -1;
            }else{
                PGE[i] = st.peek();
            }

            st.push(i);
        }

        st.clear();

        // STEP 4: Next Greater or Equal Element

        for(int i = n - 1; i >= 0; i--){

            while(!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }

            if(st.isEmpty()){
                NGE[i] = n;
            }else{
                NGE[i] = st.peek();
            }

            st.push(i);
        }

        long minSum = 0;
        long maxSum = 0;

        // STEP 5: Calculate minimum and maximum contributions

        for(int i = 0; i < n; i++){

            int minLeft = i - PSE[i];
            int minRight = NSE[i] - i;

            int maxLeft = i - PGE[i];
            int maxRight = NGE[i] - i;

            long minAns = (long) arr[i] * minLeft * minRight;

            long maxAns = (long) arr[i] * maxLeft * maxRight;

            minSum += minAns;
            maxSum += maxAns;
        }

        // STEP 6: Calculate a sum of subarray ranges

        System.out.println("Minimum Sum : " + minSum);
        System.out.println("Maximum Sum : " + maxSum);
        System.out.println("Subarray Ranges : " + (maxSum - minSum));
    }
}
