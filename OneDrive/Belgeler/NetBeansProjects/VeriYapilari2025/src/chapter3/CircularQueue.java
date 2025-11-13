/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter3;

import java.util.NoSuchElementException;

/**
 *
 * @author hasan
 * @param <T>
 */

public class CircularQueue<T extends Comparable<T>> {

    private final T[] dizi;
    private int front;
    private int rear;
    private final int size;
    private int count;
    
    public CircularQueue(Class<T> dataType, int size) {
        this.size = size;
        this.dizi = (T[]) java.lang.reflect.Array.newInstance(dataType, size);
        this.front = -1;
        this.rear = -1;
        count=0;
       
    }
    public void enQueue(T deger){
        if(isFull()){
            throw new IllegalStateException("kuyruk dolu");
        }
        else if(isEmpty()){
        front=rear=0;
        }
        else 
        rear=(rear+1)%size;
        
        dizi[rear]=deger;
        count++;
    }
    public T dequeue(){
    if(isEmpty())
        throw new NoSuchElementException();
    T temp=dizi[front];
    if(front==rear){
        front=rear=-1;
        count--;}
    else{
        front=(front+1)%size;
        count--;}
    return temp;
    }
    
    
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return dizi[front];
    }
    public int count() {
        return count;
    }

    private boolean isEmpty() {
        return count==0;//ront==-1;//
    }
    private boolean isFull() {
        return count==size;//(rear+1)%size==front;
    }
}

