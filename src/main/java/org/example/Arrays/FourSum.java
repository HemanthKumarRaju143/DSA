package org.example.Arrays;

import java.util.*;

public class FourSum {
    public static void main(String[] args) {
        int arr[] = {1, -2, 3, 5, 7, 9};


    }

//  TC = O(n^4)
//  SC = O(k + k) = O(k)
    public static void brute(int arr[] , int target){
        Set<List<Integer>> uniq = new HashSet<>();

        int n = arr.length;
        for(int i = 0 ; i < n-3; i++){
            for(int j = i + 1 ; j < n-2; j++){
                for(int k = j + 1 ; k < n-1 ; k++){
                    for(int l = k + 1 ; l < n ; l++){
                        int sum = arr[i] + arr[j] + arr[k] + arr[l];
                        if(sum == target){
                            List<Integer> list = Arrays.asList(arr[i] , arr[j] , arr[k] , arr[l]);
                            Collections.sort(list);
                            uniq.add(list);
                        }
                    }
                }
            }
        }

        List<List<Integer>> ans = new ArrayList<>(uniq);
        System.out.println(ans);
    }

//  TC = O(n^3)
//  SC = O(n + k + k) = O(n + k) n for loop set , k for uniq triplets , k for List
    public static void better(int arr[] , int target){
        Set<List<Integer>> uniq = new HashSet<>();

        int n = arr.length;
        for(int i = 0 ; i < n-3; i++){
            for(int j = i + 1 ; j < n-2 ; j++){
                Set<Integer> set = new HashSet<>();
                for(int k = j + 1 ; k < n ; k++){
                    int find =  target - (arr[i] + arr[j] + arr[k]) ;
                        if(set.contains(find)){
                            List<Integer> list = Arrays.asList(arr[i] , arr[j] , arr[k] , find);
                            Collections.sort(list);
                            uniq.add(list);
                        }

                        set.add(arr[k]);
                }
            }
        }

        List<List<Integer>> ans = new ArrayList<>(uniq);
        System.out.println(ans);
    }

//  TC = O(n*log(n) + n^3) = O(n^3)
//  SC = O(n) n for list
    public static void optimal(int arr[] , int target){
        Arrays.sort(arr);
        List<List<Integer>> ans = new ArrayList<>();

        int n = arr.length;
        for(int i = 0 ; i < n ; i++){
            if(i != 0 && arr[i - 1] == arr[i]){
                continue;
            }
            for(int j = i + 1 ; j < n ; j++){
                if(j > i + 1 && arr[j - 1] == arr[j]){
                    continue;
                }

                int left = j + 1;
                int right = n - 1;

                while (left < right){
                    int sum = arr[i] + arr[j] + arr[left] + arr[right];

                    if(sum == target){
                        List<Integer> list = Arrays.asList(arr[i] , arr[j] , arr[left] , arr[right]);
                        ans.add(list);

                        left++;
                        right--;

                        while(left < right && arr[left] == arr[left - 1]){
                            left++;
                        }

                        while(left < right && arr[right] == arr[right + 1]){
                            right--;
                        }
                    }else if(sum > target){
                        right--;
                    }else{
                        left++;
                    }
                }
            }
        }

        System.out.println(ans);
    }

}

