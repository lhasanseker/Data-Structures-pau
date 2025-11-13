/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter3;

/**
 *
 * @author hasan
 */

import chapter2.GenericStack;         // diğer paketlerden getir


public class test {
    public static void main(String[] args) {
        CircularQueue<Integer> q = new CircularQueue<>(Integer.class, 5);
        GenericStack<Integer>  s = new GenericStack<>(Integer.class, 5);

        q.enQueue(10);
        q.enQueue(20);
        System.out.println("dequeue: " + q.dequeue());

        s.push(99);
        System.out.println("pop: " + s.pop());
    }
}

