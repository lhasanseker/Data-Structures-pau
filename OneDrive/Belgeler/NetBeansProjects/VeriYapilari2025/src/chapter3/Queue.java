/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter3;

/**
 *
 * @author hasan
 */
public class Queue {
    int[] dizi;
    int size;
    int rear;//dizinin en baştaki eleman
    int front;//dizinin sonundaki eleman
    public Queue(int size){
        this.size=size;
        dizi=new int[size];
        rear=-1;
        front=-1;
        
    }
    void enQueue(int deger){
    if(isFull()){
        System.out.println("Kuyruk dolu");
        return;
    }
    if(isEmpty()){
    front=0;
    }
    dizi[++rear]=deger;
    }
    public int deQueue(){
    int sayi=-1;
    if(isEmpty()){
        System.out.println("kuyruk boş");
    }
    else {
        sayi=dizi[front];
        if(front==rear)
        front=rear=-1;
        else
            front++;
    }
    return sayi;
    }
    public int peek(){
    if(isEmpty()){
        System.out.println("Kuyruk bos");
        return -1;        
    }
    else return dizi[front];
    }
    private boolean isFull(){
    return rear==size-1;
    }
    private boolean isEmpty(){
    return rear==-1;
    }
}
