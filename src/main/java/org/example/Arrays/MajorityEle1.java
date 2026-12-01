package org.example.Arrays;

import java.util.HashMap;
import java.util.Map;

public class MajorityEle1 {
    public static void main(String[] args) {
        int arr[] = {7, 0, 0, 1, 7, 7, 2, 7, 7};
    }

//    using loops
//    TC = O(n^2) ans SC = O(1)
    public static void brute(int arr[]){
        for(int i = 0 ; i < arr.length ; i++){
            int count = 0;
            for(int j = 0 ; j < arr.length ; j++){
                if(i == j){
                    continue;
                }

                if(arr[i] == arr[j]){
                    count++;
                }
            }

            if(count > arr.length/3){
                System.out.println(arr[i]);
                return;
            }
        }
    }
//    using HashMap
//    TC = O(n + n) = O(n) and SC = O(n)
    public static void better(int arr[]){
        Map<Integer , Integer> map = new HashMap<>();

        for(int i = 0 ; i < arr.length ; i++){
            map.put(arr[i] , map.getOrDefault(arr[i] , 0) + 1);
        }

        for(Map.Entry<Integer , Integer> entry : map.entrySet()){
            if(entry.getValue() > arr.length/2){
                System.out.println(entry.getKey());
                break;
            }
        }
    }

//    using Boyer-Moore voting
//    TC = O(n + n) = O(n) and SC = O(1)
    public static void optimal(int arr[]){
        int count = 0;
        int ele = arr[0];

        for(int i = 1 ; i < arr.length ; i ++){
            if(count == 0){
                ele = arr[i];
                count = 1;
            } else if (ele != arr[i]) {
                count-=1;
            }else {
                count += 1;
            }
        }

        int count1 = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(ele == arr[i]){
                count1+=1;
            }
        }

        System.out.println(count1 > arr.length/2 ? ele : -1);
    }


}
