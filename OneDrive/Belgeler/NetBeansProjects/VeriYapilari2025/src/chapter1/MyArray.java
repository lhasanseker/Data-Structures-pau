/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chapter1;

/**
 *
 * @author hasan
 */
public class MyArray {
    private int[] array;
    public MyArray(int[] array){
        this.array=array;
    }
    public int[] toArray() {
    return array;
    }
    public void display(){
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
    }
    public int min(){
        int minDeger=array[0];
        for (int i = 1; i < array.length; i++) {
            if(minDeger>array[i]) minDeger=array[i];
        }
    return minDeger;
    }
    public int lineerSearch(int deger){
        int index=-1;
        for (int i = 0; i < array.length; i++) {
            if (array[i]==deger) {
                index=i;
                break;
            }
        }
        return index;
    }
    public int[] bubbleSort(){
        for (int i = 0; i < array.length-1; i++) {
            for (int j = 0; j < array.length-1-i; j++) {
                if(array[j]>array[j+1]){
                int temp=array[j];
                array[j] = array[j + 1];
                array[j + 1] = temp;
                }
            }
        }
        return array;
    }
    public int binarySearch(int deger){
        int min=0;
        int max=array.length-1;
        while(min<=max){
        int mid=(min+max)/2;
        if(array[mid]==deger) 
            return mid;
        else if(array[mid]<deger)
            min=mid+1;
        else
            max=mid-1;
        }
        return -1;
    }
}