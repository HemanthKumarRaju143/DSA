package org.example.Arrays;

import java.util.ArrayList;
import java.util.List;

public class MajorityEle2 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 1, 1, 3, 2};


    }

    public static void brute(int arr[]){
        int n = arr.length;

        List<Integer> list = new ArrayList<>();

        for(int i = 0 ; i < n ; i++){
            int count = 0;
            for(int j = 0 ; j < n ; j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }

            if(count > n/3 && !list.contains(arr[i])){
                list.add(arr[i]);
            }
        }

        System.out.println(list);
    }

//  TC = O(n + n)
//  SC = O(1)
    public static void optimal(int arr[]){
        int n = arr.length;

        int ele1 = 0;
        int ele2 = 0;

        int count1 = 0;
        int count2 = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(count1 == 0 && ele2 != arr[i]){
                ele1 = arr[i];
                count1 = 1;
            }else if(count2 == 0 && ele1 != arr[i]){
                ele2 = arr[i];
                count2 = 1;
            }else if(arr[i] == ele1){
                count1++;
            }else if(arr[i] == ele2){
                count2++;
            }else{
                count1--;
                count2--;
            }
        }

        List<Integer> ans = new ArrayList<>();

        int c1 = 0;
        int c2 = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == ele1){
                c1++;
            }else if(arr[i] == ele2){
                c2++;
            }
        }

        if(c1 > n/3){
            ans.add(ele1);
        }

        if(c2 > n/3 && ele1 != ele2){
            ans.add(ele2);
        }

        System.out.println(ans);
    }
}
