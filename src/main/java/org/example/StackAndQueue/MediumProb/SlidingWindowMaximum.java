package org.example.StackAndQueue.MediumProb;

import java.util.*;

public class SlidingWindowMaximum {
    public static void main(String[] args) {
        int arr[] = {4, 0, -1, 3, 5, 3, 6, 8};
        int k = 3;
        brute(arr , k);
        optimal(arr , k);
    }

//  TC = O((n - k)*k) = O(n*k)
//  SC = O(n + n) = O(n)
    public static void brute(int arr[] , int k){
        int n = arr.length;
        List<Integer> list = new ArrayList<>();

        for(int i = 0 ; i < n - k + 1; i++){
            int max = Integer.MIN_VALUE;
            for(int j = i ; j < k + i ; j++){
                max = Math.max(max , arr[j]);
            }

            list.add(max);
        }

        int res[] = new int[list.size()];
        for(int i = 0 ; i < list.size() ; i++){
            res[i] = list.get(i);
        }

        System.out.println(Arrays.toString(res));
    }

//  TC = O(n+n+2(n-k+1))
//  SC=O(k+(n-k+1)+1)
    public static void optimal(int arr[], int k) {

        int n = arr.length;

        if (k <= 0 || k > n) {
            return;
        }

        Deque<Integer> dq = new ArrayDeque<>();

        int res[] = new int[n - k + 1];

        dq.offer(0);

        // Step 1: Process the first window
        for (int i = 1; i < k; i++) {

            while (!dq.isEmpty() &&
                    arr[dq.peekLast()] < arr[i]) {

                dq.pollLast();
            }

            dq.offerLast(i);
        }

        // Store-first window maximum
        res[0] = arr[dq.peekFirst()];

        int i = 1;

        // Step 2: Process remaining windows
        for (int j = i + k - 1; j < n; j++) {

            int ind = dq.peekFirst();

            // Remove expired index
            if (i > ind) {
                dq.pollFirst();
            }

            // Remove smaller elements
            while (!dq.isEmpty() &&
                    arr[dq.peekLast()] < arr[j]) {

                dq.pollLast();
            }

            // Insert incoming index
            dq.offerLast(j);

            // Store current window maximum
            res[i] = arr[dq.peekFirst()];

            // Move left boundary
            i++;
        }

        System.out.println(Arrays.toString(res));
    }
}
