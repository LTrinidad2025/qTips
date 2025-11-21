package qtippie;

import java.util.ArrayList;

public class CustomQueue<T> {
    private ArrayList<T> queue;
    private final int maxSize;
    public CustomQueue(int s){
        queue = new ArrayList<T>();
        maxSize = s;
    }
    public void enqueue(T obj){
        if(queue.size() < maxSize){queue.add(obj);}
        else{System.out.println("Queue is full");}
            
    }
    public T dequeue(){
        if(queue.isEmpty()){
            System.out.println("Queue is empty");
            return null;
        }
        return queue.remove(0);
    }
    public int size(){return queue.size();}

    public void clear(){
        ArrayList<T> temp = new ArrayList<T>();
        queue = temp;
    }
}   
