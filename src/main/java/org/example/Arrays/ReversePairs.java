package org.example.Arrays;

public class ReversePairs {
    public static void main(String[] args) {
        int arr[] = {6, 4, 1, 2, 7};


    }

    public static void brute(int arr[]){
        int n = arr.length;

        int count = 0;
        for(int i = 0 ; i < n ; i++){
            for(int j = i + 1 ; j < n ; j++){
                if(arr[i] > 2L*arr[j]){
                    count++;
                }
            }
        }

        System.out.println("Reverse pairs : " + count);
    }

//  TC = O(nlogn)
//  SC = O(n) -> n for temp arr in merge func because if size increases, then temp size also increases
    public static void optimal(int arr[]){
        int res = divide(arr , 0 , arr.length - 1);
        System.out.println("Reverse pairs : " + res);
    }

    public static int divide(int arr[] , int l , int h){
        if(l >= h){
            return 0;
        }

        int mid = (l + h)/2;
        int count = 0;
        count += divide(arr , l , mid);
        count += divide(arr , mid + 1 , h);
        count += countReversePairs(arr , l , mid , h);
        merge(arr , l , mid , h);

        return count;
    }

    public static int countReversePairs(int arr[] , int l , int mid , int h){
        int left = l;
        int right = mid + 1;

        int count = 0;
        while (left <= mid && right <= h){
            if(arr[left] > 2L * arr[right]){
                count += (mid - left + 1);
                right++;
            }else {
                left++;
            }
        }

        return count;
    }

    public static void merge(int arr[] , int l , int mid , int h){
        int left = l;
        int right = mid + 1;

        int temp[] = new int[h - l + 1];
        int ind = 0;

        while (left <= mid && right <= h){
            if(arr[left] <= arr[right]){
                temp[ind++] = arr[left++];
            }else{
                temp[ind++] = arr[right++];
            }
        }

        while(left <= mid){
            temp[ind++] = arr[left++];
        }

        while(right <= h){
            temp[ind++] = arr[right++];
        }

        for(int i = 0 ; i < temp.length ; i++){
            arr[l + i] = temp[i];
        }
    }
}
