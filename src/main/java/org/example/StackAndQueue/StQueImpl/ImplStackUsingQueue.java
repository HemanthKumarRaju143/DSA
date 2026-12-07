package org.example.StackAndQueue.StQueImpl;

import java.util.LinkedList;
import java.util.Queue;

public class ImplStackUsingQueue<T> {
    Queue<T> q;

    public ImplStackUsingQueue(){
        q = new LinkedList<>();
    }

    public void push(T ele){

        int size = q.size();
        q.offer(ele);
        for(int i = 0 ; i < size ; i++){
            q.offer(q.poll());
        }
    }

    public T pop(){
       return q.poll();
    }

    public boolean isEmpty(){
        return q.isEmpty();
    }

    public void display(){
        int size = q.size();
        for(int i = 0 ; i < size ; i++){
            T ele = q.poll();
            System.out.print(ele + " ");
            q.offer(ele);
        }
    }
}
