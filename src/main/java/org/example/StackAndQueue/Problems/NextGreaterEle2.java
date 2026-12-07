package org.example.StackAndQueue.Problems;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterEle2 {
    public static void main(String[] args) {
        int arr[] = {3, 10, 4, 2, 1, 2, 6, 1, 7, 2, 9};

        brute(arr);
        optimal(arr);
    }

    public static void brute(int arr[]){
        int res[] = new int[arr.length];

        for(int i = 0 ; i < arr.length ; i++){
            boolean found = false;
            for(int j = 1 ; j < arr.length ; j++){
                int k = (i + j) % arr.length;
                if(arr[i] < arr[k]){
                    found = true;
                    res[i] = arr[k];
                    break;
                }
            }

            if(found == false){
                res[i] = -1;
            }
        }

        System.out.println(Arrays.toString(res));

    }

//  my optimal
    public static void optimal(int arr[]){
        int n = arr.length;
        int res[] = new int[2*n];
        Arrays.fill(res , -1);

        Stack<Integer> st = new Stack<>();

        for(int i = 0 ; i < n ; i++){
            res[i] = arr[i];
            res[n+i] = arr[i];
        }

        for(int i = res.length -1 ; i >= 0 ; i--){
            int ele = res[i];
            if(st.isEmpty()){
                res[i] = -1;
                st.push(ele);
            }else if(st.peek() > res[i]){
                res[i] = st.peek();
                st.push(ele);
            }else{
                while(!st.isEmpty() && st.peek() <= ele){
                    st.pop();
                }

                if(st.isEmpty()){
                    res[i] = -1;
                }else {
                    res[i] = st.peek();
                }

                st.push(ele);
            }
        }

        for(int i = n - 1 ; i >= 0 ; i--){
            arr[i] = res[i];
        }

        System.out.println(Arrays.toString(arr));
    }
}
