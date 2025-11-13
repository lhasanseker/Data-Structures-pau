/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter2;
import java.lang.reflect.Array;
/**
 *
 * @author hasan
 * @param <T>
 */
public class GenericStack<T> {
    private final T[] dizi;
    private int top;
    private final int size;
    public GenericStack(Class<T> dataType,int size){
    this.dizi=(T[]) Array.newInstance(dataType, size);
    this.top=-1;//yıgın bos
    this.size=size;
    }
    public void push(T value){
        if(isFull()){
        System.out.println("stack dolu ekleme yapılmaz");
        return;
        }
        else{
        dizi[++top]=value;
        }
        }
    public T pop(){
        if(isEmpty()){
            System.out.println("Yıgın bos");
            return null;
        }
        else{
        return dizi[top--];
        }
        }

    private boolean isFull() {
        return size-1==top;
    }

    private boolean isEmpty() {
        return top==-1;
    }
    public T peek(){
     if(isEmpty()){
            System.out.println("Yıgın bos");
            return null;
    }
     else{
         return dizi[top];
     }
    }
     

}
