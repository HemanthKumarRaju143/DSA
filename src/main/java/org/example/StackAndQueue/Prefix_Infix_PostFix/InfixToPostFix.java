package org.example.StackAndQueue.Prefix_Infix_PostFix;

import java.util.Stack;

public class InfixToPostFix {
    public static void main(String[] args) {
        String s =  "a+b*c";

        Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch == '('){
                st.push(ch);
            }else if(Character.isLetter(ch)){
                sb.append(ch);
            }else if(ch == ')'){
                while(!st.isEmpty() && st.peek() != '('){
                    sb.append(st.pop());
                }

                if(!st.isEmpty()){
                    st.pop();
                }
            }else{
                while(!st.isEmpty() && priority(ch) <= priority(st.peek()) && st.peek() != '(' && ch != '^'){
                    sb.append(st.pop());
                }

                st.push(ch);
            }
        }

        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        System.out.println(sb.toString());
    }

    public static int priority(char ch){
        if(ch == '^'){
            return 3;
        } else if (ch == '/' || ch == '*') {
            return 2;
        }else if(ch == '+' || ch == '-'){
            return 1;
        }

        return -1;
    }
}
