package org.example.Arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindTheMissingAndRepeatingNumber {
    public static void main(String[] args) {
        int arr[] = {3, 5, 4, 1, 1};

    }

    public static void brute(int arr[]){
        int dup = -1;
        Set<Integer> uniq = new HashSet<>();
        for(int i : arr){
            if(uniq.contains(i)){
                dup = i;
                break;
            }

            uniq.add(i);
        }

        int n = arr.length;
        int expectedSum = (n*(n+1))/2;
        int actualSum = 0;
        for(int i : arr){
            actualSum += i;
        }

        int missing = expectedSum - (actualSum - dup);
        System.out.println("missing : " + missing + " duplicate " + dup);
    }

//  TC = O(n)
//  SC = O(1)
    public static void optimal(int arr[]){
        int n = arr.length;
        long X = n*(n + 1L)/2;
        long Xsq = n*(n+1L)*(2L*n + 1)/6;

        int Y = 0;
        int Ysq = 0;
        for(int i : arr){
            Y += i;
            Ysq += i*i;
        }

        long difference = X - Y;
        long sqdiff = Xsq - Ysq;

        long sumOfAns = (sqdiff)/difference;

        long missing = (sumOfAns + difference)/2;
        long dup = missing - difference;
        int res[] = new int[]{(int) missing , (int) dup};

        System.out.println(Arrays.toString(res));
    }
}
