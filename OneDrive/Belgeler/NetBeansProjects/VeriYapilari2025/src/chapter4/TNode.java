/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter4;

/**
 *
 * @author hasan
 * @param <T>
 */
public class TNode<T extends Comparable>{
    T value;
    TNode<T> right;
    TNode<T> left;
    public TNode(T val){
    this.value=val;
    }
    @Override
    public String toString(){
        return String.valueOf(value);
    }

}
