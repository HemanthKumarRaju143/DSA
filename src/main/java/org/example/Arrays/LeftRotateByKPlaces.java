package org.example.Arrays;

import java.util.Arrays;

public class LeftRotateByKPlaces {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6};
        int k = 2;
        k = k%arr.length;
    }

//   T(n,k)=k*(n-1) k = outer Loop and (n - 1) inner loop , total -> TC = O(n*n);
//   SC = O(1);
    public static void bruteForce(int arr[], int k) {

        int n = arr.length;

        if (n == 0) return;

        k = k % n;

        for (int i = 0; i < k; i++) {

            int temp = arr[0];

            for (int j = 0; j < n - 1; j++) {

                arr[j] = arr[j + 1];
            }

            arr[n - 1] = temp;
        }
    }

//    Using a temporary array
//    T(n,k) = O(k)+O(n-k)+O(k) ==> TC = O(n)
//    SC = O(k) for extra array
    public static void better(int arr[], int k) {

        int n = arr.length;

        if (n == 0) return;

        k = k % n;

        if (k == 0) return;

        int temp[] = new int[k];

        // Step 1: Store first k elements
        for (int i = 0; i < k; i++) {

            temp[i] = arr[i];
        }

        // Step 2: Shift remaining elements
        for (int i = k; i < n; i++) {

            arr[i - k] = arr[i];
        }

        // Step 3: Copy temporary elements to end
        for (int i = n - k; i < n; i++) {

            arr[i] = temp[i - (n - k)];
        }
    }

//    TC =
    public static void optimal(int arr[] , int k){
        int l = 0;
        int h = k - 1;
        while (l < h){
            int t = arr[l];
            arr[l] = arr[h];
            arr[h] = t;

            l += 1;
            h -= 1;
        }

        l = k;
        h = arr.length - 1;
        while (l < h){
            int t = arr[l];
            arr[l] = arr[h];
            arr[h] = t;

            l += 1;
            h -= 1;
        }

        l = 0;
        h = arr.length - 1;
        while (l < h){
            int t = arr[l];
            arr[l] = arr[h];
            arr[h] = t;

            l += 1;
            h -= 1;
        }

        System.out.println(Arrays.toString(arr));
    }
}
