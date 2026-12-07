package org.example.StackAndQueue.StQueImpl;

import java.util.Stack;

public class ImplQueueUsingStack<T> {
    private Stack<T> s;
    private Stack<T> s2;

    public ImplQueueUsingStack(){
        s = new Stack<>();
        s2 = new Stack<>();
    }

    public void offer(T ele){
        while(!s.isEmpty()){
            s2.push(s.pop());
        }

        s.push(ele);

        while(!s2.isEmpty()){
            s.push(s2.pop());
        }
    }

    public T poll(){
        return s.pop();
    }

    public T peek(){
        return s.peek();
    }

    public boolean isEmpty(){
        return s.isEmpty();
    }

    public void display(){
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s2.push(s.pop());
        }

        while(!s2.isEmpty()){
            s.push(s2.pop());
        }
    }
}
