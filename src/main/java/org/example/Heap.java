package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Heap<T extends Comparable<T>> {

    private ArrayList<T> list; // As heap is actually an array which can be represented as a tree

    public Heap(){
        list = new ArrayList<>();
    }

    public void swap(int first, int second){
        T temp = list.get(first);
        list.set(first,list.get(second));
        list.set(second,temp);
    }

    /* root = i = 1   for 0 1-1
    parent(i) = i/2
    left(i) = 2i;
    right(i) = 2i+1
     */

    /* root = i = 0
    parent(i) = i-1/2
    left(i) = 2i+1;
    right(i) = 2i+2
     */
    private int parent(int index){
        return (index-1)/2;
    }

    private int left(int index){
        return 2*index + 1;
    }

    private int right(int index){
        return 2*index + 2;
    }

    public void insert(T value){
        list.add(value);
        upheap(list.size()-1);
    }

    //list.get(parent(i)) = 2, list.get(i) = 1
    private void upheap(int i) {
        if(i==0) return;
        if(list.get(parent(i)).compareTo(list.get(i))>0){  // if parent is greater than current object
            swap(parent(i),i);
            upheap(--i);
        }
    }

    private T remove() throws Exception{
        if(list.isEmpty()) throw new Exception("list is empty");

        T elem = list.getFirst();
        T lastElem = list.removeLast();
        if(!list.isEmpty()){
            list.set(0,lastElem);
            downHeap(0);
        }
        return elem;
    }

    private void downHeap(int i) {
        int minIndex = 0;
        int left = left(i);
        int right = right(i);

        if(left < list.size() && list.get(left).compareTo(list.get(minIndex))>0){
            minIndex = left;
        }
        if(right < list.size() && list.get(right).compareTo(list.get(minIndex))>0){
            minIndex = right;
        }

        if(minIndex!=0){
            swap(minIndex,i);
            downHeap(minIndex);
        }
    }

    @Override
    public String toString() {
        return "Heap{" +
                "list=" + list +
                '}';
    }

    public List<T> heapSort() throws Exception {
        List<T> resList = new ArrayList<>();
        while (!list.isEmpty()){
            resList.add(this.remove());
        }
        return resList;
    }
}
