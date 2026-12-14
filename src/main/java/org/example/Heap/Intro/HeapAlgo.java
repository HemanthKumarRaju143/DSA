package org.example.Heap.Intro;

import java.util.ArrayList;

public class HeapAlgo<T extends Comparable<T>> {

    private ArrayList<T> list;

    public HeapAlgo(){
        list = new ArrayList<>();
    }

    public int parent(int i){
        return (i - 1) / 2;
    }

    public int left(int i){
        return 2 * i + 1;
    }

    public int right(int i){
        return 2 * i + 2;
    }

    // Insertion
    public void insert(T ele){

        list.add(ele);

        upheap(list.size() - 1);
    }

    // Heapify Up
    private void upheap(int ind){

        if(ind == 0){
            return;
        }

        int pInd = parent(ind);

        if(list.get(pInd).compareTo(list.get(ind)) > 0){

            T first = list.get(pInd);
            T second = list.get(ind);

            list.set(pInd, second);
            list.set(ind, first);

            upheap(pInd);
        }
    }

    // Remove minimum element
    public T remove() throws Exception{

        if(list.isEmpty()){
            throw new Exception(
                    "Removing from an empty heap..."
            );
        }

        T temp = list.get(0);

        T last = list.remove(list.size() - 1);

        if(!list.isEmpty()){

            list.set(0, last);

            downHeap(0);
        }

        return temp;
    }

    // Heapify Down
    private void downHeap(int ind){

        int min = ind;

        int left = left(ind);
        int right = right(ind);

        if(left < list.size() &&
                list.get(min).compareTo(list.get(left)) > 0){

            min = left;
        }

        if(right < list.size() &&
                list.get(min).compareTo(list.get(right)) > 0){

            min = right;
        }

        if(min != ind){

            T first = list.get(min);
            T second = list.get(ind);

            list.set(min, second);
            list.set(ind, first);

            downHeap(min);
        }
    }

    // Return elements in sorted order
    public ArrayList<T> display() throws Exception{

        ArrayList<T> data = new ArrayList<>();

        while(!list.isEmpty()){
            data.add(this.remove());
        }

        return data;
    }
}