/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
/**
 *
 * @author hasan
 */
public class stack {
    public boolean search(Stack<Integer> s,int sayi){
        Stack<Integer> temp=new Stack<>();
        boolean found=false;
        while(!s.isEmpty()){
            temp.push(s.pop());
            if(sayi==temp.peek()){
                found=true;
                break;
            }
        }
        while(!temp.isEmpty()){
        s.push(temp.pop());
        }
        return found;
    }
    public int findMin(Stack<Integer> s){
        int min=Integer.MAX_VALUE;
        Stack<Integer> temp=new Stack<>();
        if (s.isEmpty()) throw new IllegalArgumentException("Stack boş! Min değer bulunamaz.");
        while(!s.isEmpty()){
            temp.push(s.pop());
            if(temp.peek()<min){
            min=temp.peek();
            }
        }
        while(!temp.isEmpty()){
        s.push(temp.pop());
        }
    return min;
    }
    public void remove(Stack<Integer> s,int sayi){
        Stack<Integer> temp=new Stack<>();
        boolean found=false;
        while(!s.isEmpty()){
            int degisken=s.pop();
            if(!found && degisken == sayi)
                found=true;
            else{
            temp.push(degisken);
            }
        }
        while(!temp.isEmpty()){
        s.push(temp.pop());
        }
    }
    public Stack<Integer> mergeAndSort(Stack<Integer> s1,Stack<Integer> s2){//Liste yapısı ile sıralama kullanıldı.
    Stack<Integer> newStack=new Stack<>();
    Stack<Integer> temp1=new Stack<>();
    Stack<Integer> temp2=new Stack<>();
    int degisken;
    List<Integer> all = new ArrayList<>();
    while(!s1.isEmpty()){
    degisken=s1.pop();
    all.add(degisken);
    temp1.push(degisken);
    }
    while(!s2.isEmpty()){
    degisken=s2.pop();
    all.add(degisken);
    temp2.push(degisken);
    }
    while(!temp1.isEmpty())
        s1.push(temp1.pop());
     while(!temp2.isEmpty())
        s2.push(temp2.pop());
    Collections.sort(all);
    for (int i = all.size()-1; i >= 0; i--) 
        newStack.push(all.get(i));
    return newStack;
    }
    static Stack<Integer> copy(Stack<Integer> src) {
        Stack<Integer> temp = new Stack<>();
        Stack<Integer> copy = new Stack<>();

        // src -> temp (terslenir)
        while (!src.isEmpty()) {
            temp.push(src.pop());
        }
        // temp -> src ve copy (orijinal sıra geri kurulur; copy aynı sırayı alır)
        while (!temp.isEmpty()) {
            int v = temp.pop();
            src.push(v);
            copy.push(v);
        }
        return copy;
    }
     public Stack<Integer> mergeAndSortNoList(Stack<Integer> s1,Stack<Integer> s2){
     Stack<Integer> temp=new Stack<>();
     Stack<Integer> result=new Stack<>();
     Stack<Integer> cpy1=copy(s1);
     Stack<Integer> cpy2=copy(s2);
     while(!cpy1.isEmpty()){
     temp.push(cpy1.pop());
     }
     while(!cpy2.isEmpty()){
     temp.push(cpy2.pop());
     }
     while(!temp.isEmpty()){
     int deger=temp.pop();
        while(!result.isEmpty()&&result.peek()<deger)
            temp.push(result.pop());
    result.push(deger);
     
     }
     return result;
     }

}
