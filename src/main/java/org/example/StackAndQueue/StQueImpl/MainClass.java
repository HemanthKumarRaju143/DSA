package org.example.StackAndQueue.StQueImpl;

public class MainClass {
    public static void main(String[] args) {
        ImplementStackUsingArrays<Integer> s = new ImplementStackUsingArrays<>();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        s.pop();
        s.display();

        ImplementStackUsingArrays<String> s1 = new ImplementStackUsingArrays<>();
        s1.push("Hemanth");
        s1.push("Kumar");
        s1.push("Raju");

        s1.display();

        s1.pop();
        s1.display();

        ImplementQueueUsingArrays<Integer> q = new ImplementQueueUsingArrays<>();
        q.display();

        q.offer(10);
        q.offer(20);
        q.offer(30);

        q.display();

        q.poll();

        q.display();
    }
}
