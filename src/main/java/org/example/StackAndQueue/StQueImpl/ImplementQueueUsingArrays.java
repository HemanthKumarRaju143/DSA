package org.example.StackAndQueue.StQueImpl;

public class ImplementQueueUsingArrays<T> {
    private T arr[];
    private int front;
    private int rear;

    public ImplementQueueUsingArrays(){
       arr = (T[]) new Object[10];
       front = -1;
       rear = -1;
    }

    public void offer(T ele){
        if((rear + 1) % arr.length == front){
            System.out.println("Queue is full");
            return;
        }

        if(front == -1){
            front = 0;
            rear = 0;
        }else{
            rear = (rear + 1)%arr.length;
        }

        arr[rear] = ele;
    }

    public T poll(){
        if(front == -1){
            System.out.println("Queue is Empty...");
            return null;
        }

        T ele = arr[front];

        if(front == rear){
            front = -1;
            rear = -1;
        }else{
            front = (front + 1)%arr.length;
        }

        return ele;
    }

    public T peek(){
        if(arr.length == 0){
            System.out.println("Queue is Empty...");
            return null;
        }

        return arr[front];
    }

    public boolean isEmpty(){
        return front == -1;
    }

    public void display(){
        if(front == -1){
            System.out.println("Queue is Empty...");
            return;
        }

        int end = (rear >= front) ? rear : rear + arr.length;

        for(int i = front ; i <= end ; i++){
            System.out.print(arr[i % arr.length] + " ");
        }

        System.out.println();
    }
}
