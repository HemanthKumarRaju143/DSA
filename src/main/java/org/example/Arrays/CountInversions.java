package org.example.Arrays;

public class CountInversions {
    public static void main(String[] args) {
        int arr[] = {2, 3, 7, 1, 3, 5};

    }

//  TC = O(n*n)
//  SC = O(1)
    public static void brute(int arr[]){
        int n = arr.length;

        int maxCount = 0;
        for(int i = 0 ; i < arr.length ; i++){
            int count = 0;
            for (int j = i + 1 ; j < arr.length ; j++){
                if(i < j && arr[i] > arr[j]){
                    count++;
                }
            }
            maxCount += count;
        }

        System.out.println("No of inversions " + maxCount);
    }

//  TC = O(nlogn)
//  SC = O(1)
    public static void optimal(int arr[]){
        int res = divide(arr , 0 , arr.length - 1);

        System.out.println("No of inversions " + res);
    }

    public static int divide(int arr[] , int l ,int h){
        if(l >= h){
            return 0;
        }

        int mid = (l + h)/2;
        int count = 0;
        count += divide(arr , l , mid);
        count += divide(arr , mid + 1 , h);
        count += mergeArr(arr , l , mid , h);

        return count;
    }

    public static int mergeArr(int[] arr, int l, int mid, int h) {
        int count = 0;

        int left = l;
        int right = mid + 1;
        int k = 0;

        int[] temp = new int[h - l + 1];

        while (left <= mid && right <= h) {
            if (arr[left] <= arr[right]) {
                temp[k++] = arr[left++];
            } else {
                temp[k++] = arr[right++];

                count += mid - left + 1;
            }
        }

        while (left <= mid) {
            temp[k++] = arr[left++];
        }

        while (right <= h) {
            temp[k++] = arr[right++];
        }

        for (int i = 0; i < temp.length; i++) {
            arr[l + i] = temp[i];
        }

        return count;
    }
}
