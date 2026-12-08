package org.example.StackAndQueue.Problems;

import java.util.Arrays;
import java.util.Stack;
import java.util.ArrayList;
import java.util.List;

public class AstroidCollision {

    public static void main(String[] args) {

        int arr[] = {1, 2, 3, -4, -2};

        // ADDED: Call both methods
        brute(arr);
        optimal(arr);
    }

    // TC = O(N * N) = O(N²)
    // SC = O(N)
    public static void brute(int arr[]){

        List<Integer> list = new ArrayList<>();

        for(int num : arr){
            list.add(num);
        }

        int i = 0;

        while(i < list.size() - 1){

            int left = list.get(i);
            int right = list.get(i + 1);

            // Check whether collision is possible
            if(left > 0 && right < 0){

                if(left < -right){

                    // Left asteroid is destroyed
                    list.remove(i);

                }else if(left > -right){

                    // Right asteroid is destroyed
                    list.remove(i + 1);

                }else{

                    // Both asteroids are destroyed
                    list.remove(i + 1);
                    list.remove(i);
                }

                // Move backwards to check another collision
                if(i > 0){
                    i--;
                }

            }else{
                i++;
            }
        }

        System.out.println(list);
    }

    // TC = O(N + N + N) = O(N)
    // SC = O(N)
    public static void optimal(int arr[]){

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < arr.length; i++){

            int cv = arr[i];

            if(cv > 0){

                st.push(cv);

            }else{

                while(!st.isEmpty() && st.peek() > 0
                        && st.peek() < -cv){

                    st.pop();
                }

                if(!st.isEmpty() && st.peek() == -cv){

                    st.pop();

                }else if(st.isEmpty() || st.peek() < 0){

                    st.push(cv);
                }
            }
        }

        int res[] = new int[st.size()];

        for(int i = res.length - 1; i >= 0; i--){
            res[i] = st.pop();
        }

        // CHANGED: Print res instead of arr
        System.out.println(Arrays.toString(res));
    }
}