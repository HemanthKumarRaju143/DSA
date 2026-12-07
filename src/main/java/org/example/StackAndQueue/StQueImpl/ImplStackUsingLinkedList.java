package org.example.StackAndQueue.StQueImpl;

public class ImplStackUsingLinkedList<T> {
    private Node head;
    private int size;

    public class Node {
        private T data;
        private Node next;

        public Node(T data) {
            this.data = data;
        }
    }

    public ImplStackUsingLinkedList(){
        head = null;
        size = 0;
    }

        public void push(T ele){
            Node n = new Node(ele);

            if(head == null){
                head = n;
            }else{
                n.next = head;
                head = n;
            }

            size++;
        }

        public T pop(){
            if(head == null){
                System.out.println("Stack is empty...");
                return null;
            }

            T ele = head.data;
            head = head.next;
            size--;

            return ele;
        }

        public T peek(){
            if(head == null){
                System.out.println("Stack is empty...");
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
}
