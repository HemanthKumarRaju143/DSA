package org.example.Arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UnionOfTwoSortedArrays {
    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4, 5};
        int arr2[] = {1, 2, 7};

    }

    public static void brute(int arr1[] , int arr2[]){
        Set<Integer> uniq = new HashSet<>();
        for(int i : arr1){
            uniq.add(i);
        }

        for(int i : arr2){
            uniq.add(i);
        }
    }

//  T(n,m)=(i+j)+(n-i)+(m-j) => O(n + m)
//  SC = O(n + m)
    public static void optimal(int arr1[], int arr2[]) {

        int n = arr1.length;
        int m = arr2.length;

        int i = 0;
        int j = 0;

        List<Integer> union = new ArrayList<>();

        // Step 1: Traverse both arrays
        while (i < n && j < m) {

            if (arr1[i] <= arr2[j]) {

                if (union.isEmpty() ||
                        union.get(union.size() - 1) != arr1[i]) {

                    union.add(arr1[i]);
                }

                i++;

            } else {

                if (union.isEmpty() ||
                        union.get(union.size() - 1) != arr2[j]) {

                    union.add(arr2[j]);
                }

                j++;
            }
        }

        // Step 2: Remaining elements of arr1
        while (i < n) {

            if (union.isEmpty() ||
                    union.get(union.size() - 1) != arr1[i]) {

                union.add(arr1[i]);
            }

            i++;
        }

        // Step 3: Remaining elements of arr2
        while (j < m) {

            if (union.isEmpty() ||
                    union.get(union.size() - 1) != arr2[j]) {

                union.add(arr2[j]);
            }

            j++;
        }

        System.out.println(union);
    }
}
