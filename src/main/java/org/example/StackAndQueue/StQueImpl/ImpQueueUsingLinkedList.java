package org.example.StackAndQueue.StQueImpl;

public class ImpQueueUsingLinkedList<T> {
    private Node head;
    private int size;

    public class Node{
       private T data;
       private Node next;

       public Node(T data){
           this.data = data;
       }
    }

    public ImpQueueUsingLinkedList(){
        head = null;
        size = 0;
    }

    public void offer(T ele){
        Node n = new Node(ele);

        if(head == null){
            head = n;
        }else{
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }

            temp.next = n;
        }

        size++;
    }

    public T pop(){
        if(head == null){
            System.out.println("Queue is Empty...");
            return null;
        }

        T ele = head.data;
        head = head.next;
        size--;
        return ele;
    }

    public T peek(){
        if(head == null){
            System.out.println("Queue is Empty...");
            return null;
        }

        return head.data;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public int size(){
        return size;
    }

    public void display(){
        if(head == null){
            System.out.println("Queue is Empty...");
            return;
        }

        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
