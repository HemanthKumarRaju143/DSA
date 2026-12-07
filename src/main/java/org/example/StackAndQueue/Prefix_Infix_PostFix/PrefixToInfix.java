package org.example.StackAndQueue.Prefix_Infix_PostFix;

import java.util.Stack;

public class PrefixToInfix {
    public static void main(String[] args) {
        String s = "+ab";

        Stack<String> st = new Stack<>();
        for(int i = s.length() - 1 ; i >= 0 ; i--){
            char ch = s.charAt(i);

            if(Character.isLetter(ch)){
                st.push(String.valueOf(ch));
            }else{
                if(st.size() < 2){
                    System.out.println(" ");
                    return;
                }

                String s1 = st.pop();
                String s2 = st.pop();

                String res = "(" + s1 + ch + s2 + ")";
                st.push(res);
            }
        }

        if(st.size() != 1){
            System.out.println(" ");
            return;
        }

        System.out.println(st.pop());
    }
}
