package org.example.Recursion.Hard;

import java.util.ArrayList;
import java.util.List;

public class PalindromePartitioning {
    public static void main(String[] args) {
        String s = "aabaa";

        List<List<String>> ans = new ArrayList<>();
        List<String> store = new ArrayList<>();
        dfs(s , 0 , store , ans);

        System.out.println(ans);
    }

    public static void dfs(String s , int ind , List<String> store , List<List<String>> ans){
        if(ind == s.length()){
            ans.add(new ArrayList<>(store));
            return;
        }

        for(int i = ind ; i < s.length() ; i++){
            String ss = s.substring(ind , i + 1);
            if(isPalindrome(ss)){
                store.add(ss);

                dfs(s , i + 1 , store , ans);

                store.remove(store.size() - 1);
            }
        }
    }

    public static boolean isPalindrome(String s){
        int i = 0;
        int j = s.length() - 1;

        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }

            i++;
            j--;
        }

        return true;
    }
}
