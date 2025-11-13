
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter1;
import java.util.Arrays;

/**
 *
 * @author hasan
 */
public class Main {
    public static void main(String[] args) {
        int[] sayilar = {8, 3, 6, 1, 9, 2};
        MyArray dizi = new MyArray(sayilar);

        System.out.println(" Orijinal Dizi:");
        dizi.display();

        System.out.println("\n en kucuk deger:");
        System.out.println(dizi.min());

        System.out.println("\n Linear Search (6 ariyoruz):");
        System.out.println("Index: " + dizi.lineerSearch(6));

        System.out.println("\n Dizi sialanior (bubbleSort):");
        dizi.bubbleSort();
        dizi.display();

        System.out.println("\n Binary Search (9 ariyoruz):");
        System.out.println("Index: " + dizi.binarySearch(9));

        System.out.println("\n Binary Search (7 arioruz - yok):");
        System.out.println("Index: " + dizi.binarySearch(7));

        System.out.println("\n SiraliDizi:");
        System.out.println(Arrays.toString(dizi.toArray()));
    }
}
