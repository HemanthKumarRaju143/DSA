package org.example.Arrays;

import java.util.*;

public class ThreeSum {
    public static void main(String[] args) {
        int arr[] = {2, -2, 0, 3, -3, 5};
        int target = 0;
    }

//  TC = O(n*n*n)
//  SC = O(k) k for storing k uniq triplets
    public static void brute(int arr[] , int target){
        Set<List<Integer>> uniq = new HashSet<>();
        int n = arr.length;

       for(int i = 0 ; i < n ; i++){
           for(int j = i + 1 ; j < n ; j++){
               for(int k = j + 1 ; k < n ; k++){
                   long sum =(long)arr[i] + arr[j] + arr[k];

                   if(sum == target){
                       List<Integer> list = Arrays.asList(arr[i] , arr[j] , arr[k]);
                       Collections.sort(list);
                       uniq.add(list);
                   }
               }
           }
       }

       List<List<Integer>> ans = new ArrayList<>(uniq);
        System.out.println(ans);
    }

//  TC = O(n*n)
//  SC = O(k + n) k for distinct triplets , n for set storing values
    public static void better(int arr[] , int target){
        Set<List<Integer>> uniq = new HashSet<>();
        int n = arr.length;

        for(int i = 0 ; i < arr.length ; i++){
            Set<Integer> set = new HashSet<>();
            for(int j = i + 1 ; j < arr.length ; j++){
                int find =  -(arr[i] + arr[j]);

                if(set.contains(find)){
                    List<Integer> list = Arrays.asList(arr[i] , arr[j] , find);
                    Collections.sort(list);
                    uniq.add(list);
                }
            }
        }

        List<List<Integer>> ans = new ArrayList<>(uniq);
        System.out.println(ans);
    }

//  TC = O(n*log(n) + n * n) = O(n*n)
//  SC = O(n)
    public static void optimal(int arr[] , int target){
        Arrays.sort(arr);
        List<List<Integer>> ans = new ArrayList<>();

        int n = arr.length;
        for(int i = 0 ; i < n - 2 ; i++){
            if(i != 0 && arr[i] == arr[i - 1]){
                continue;
            }
            int left = i + 1;
            int right = n - 1;

            while (left < right){
                int sum = arr[i] + arr[left] + arr[right];

                if(sum == target){
                    List<Integer> list = Arrays.asList(arr[i] , arr[left] , arr[right]);
                    ans.add(list);

                    left++;
                    right--;

                    while(left < right && arr[left] == arr[left - 1]){
                        left++;
                    }

                    while ((left < right) && arr[right] == arr[right + 1]){
                        right--;
                    }
                }else if(sum > target){
                    right--;
                }else {
                    left++;
                }
            }
        }

        System.out.println(ans);
    }
}
