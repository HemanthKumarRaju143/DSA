package org.example.StackAndQueue.StQueImpl;

public class ImplementStackUsingArrays<T> {
    private T arr[];
    private int ind;

    public ImplementStackUsingArrays(){
        arr = (T[]) new Object[10];
        ind = -1;
    }

    public void push(T ele){
        if(arr.length == ind){
            System.out.println("Stack OverFlow");
            return;
        }

        ind = ind + 1;
        arr[ind] = ele;
    }

    public T pop(){
       if(ind == -1){
           System.out.println("Stack UnderFlow...");
           return null;
       }

       T ele = arr[ind--];
       return ele;
    }

    public T peek(){
        if(ind == -1){
            System.out.println("Stack UnderFlow...");
            return null;
        }

        return arr[ind];
    }

    public boolean isEmpty(){
        return ind == -1;
    }

    public void display(){
        if (ind == -1) {
            System.out.println("Stack is Empty");
            return;
        }

        for (int i = ind; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }
}
