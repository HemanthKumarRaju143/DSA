package org.example.StackAndQueue.Problems;

import java.util.Stack;

public class BalancedParanthesis {
    public static void main(String[] args) {
        String s = "()[{}()]";

        optimal(s);
    }

//  TC = O(n)
//  SC = O(n)
    public static void optimal(String s){
        if(s == ""){
            System.out.println("Valid");
            return;
        }

        Stack<Character> st = new Stack<>();

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '['){
                st.push(ch);
            }else {
                if(st.isEmpty()){
                    System.out.println("Not Valid");
                    return;
                }

                if(ch == ']' && st.peek() == '['){
                    st.pop();
                } else if (ch == '}' && st.peek() == '{') {
                    st.pop();
                } else if (ch == ')' && st.peek() == '(') {
                    st.pop();
                } else {
                    System.out.println("Not valid...");
                    return;
                }
            }
        }

        System.out.println(st.isEmpty() ? "Valid" : "Not Valid");
    }
}