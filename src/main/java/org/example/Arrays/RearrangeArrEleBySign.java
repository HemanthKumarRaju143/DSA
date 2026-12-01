package org.example.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RearrangeArrEleBySign {
    public static void main(String[] args) {
        int arr[] = {2, 4, 5, -1, -3, -4};


    }

//  if pos == neg
//  TC = O(n + n/2) = O(n) n for storing eles in lists and n/2 for we are traversing only pos list
//  SC = O(n/2 + n/2) = O(n)
    public static void brute(int arr[]){
        List<Integer> posList = new ArrayList<>();
        List<Integer> negList = new ArrayList<>();

        for(int i : arr){
            if(i > 0){
                posList.add(i);
            }else {
                negList.add(i);
            }
        }


        int neg = 1;
        int pos = 0;
        for(int i = 0 ; i < posList.size() ; i++){
            arr[pos] = posList.get(i);
            arr[neg] = negList.get(i);

            pos += 2;
            neg += 2;
        }

        System.out.println(Arrays.toString(arr));
    }

//  neg > pos || pos > neg
//  TC = O(n)
//  SC = O(n)
    public static void brute1(int arr[]){
        List<Integer> posList = new ArrayList<>();
        List<Integer> negList = new ArrayList<>();

        for(int i : arr){
            if(i > 0){
                posList.add(i);
            }else {
                negList.add(i);
            }
        }

        if(posList.size() > negList.size()){
            int pos = 0;
            int neg = 1;

            for(int i = 0 ; i < negList.size() ; i++){
                arr[pos] = posList.get(i);
                arr[neg] = negList.get(i);

                pos += 2;
                neg += 2;
            }

            int index = negList.size();
            while (index < posList.size()){
                arr[pos++] = posList.get(index++);
            }
        }else{
            int pos = 0;
            int neg = 1;

            for(int i = 0 ; i < posList.size() ; i++){
                arr[pos] = posList.get(i);
                arr[neg] = negList.get(i);

                pos += 2;
                neg += 2;
            }

            int index = posList.size();

            while (index < negList.size()) {

                arr[pos] = negList.get(index);

                pos++;
                index++;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

//  TC = O(n)
//  SC = O(n)
    public static void optimal(int arr[]){
        int pos = 0;
        int neg = 1;

        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] > 0){
                arr[pos] = arr[i];
                pos += 2;
            }else {
                arr[neg] = arr[i];
                neg += 2;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
