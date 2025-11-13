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
public class BinarySearchTree<T extends Comparable> {
    private TNode<T> root;
    public void insert(T val){
     TNode<T> newNode=new TNode<>(val);
     if(root==null){   //kök deger nullsa yani agac boşsa ilk nodu ekle
       root=newNode;
    }
     else{                                          //agac boş değilse
       TNode<T> iterator=root;
        while(true){
            if(val.compareTo(iterator.value)<0){        //eklenecek deger iteratorden küçükse.
                if(iterator.left==null){                //iteratorun solu boşsa oraya yeni node eklenir.
                    iterator.left=newNode;
                    return;
                }
                else                                    //solu boş değilse yeni iterator mevcut iteratorun solundaki değer olur işlemler tekrarlanır.
                    iterator=iterator.left;
            }
            else if(val.compareTo(iterator.value)>0){   //eklenecek deger iteratorden büyükse sağ taraf için aynı seyler uygulanır.
                if(iterator.right==null){
                    iterator.right=newNode;
                    return;
                }
                else
                    iterator=iterator.right;
        
            }
            else{                                         //büyük veya küçük değilse eşittir ve agaca eklenemez.
                System.out.println("deger agacta var");
                return;
            }
        }
     }
    }
    public void preOrder(){ //preOrder metodu agactaki verileri NLR yapısı ile yazdırır.Overloading yapmamızın sebebi private olan roota erişimi engellemektir
    preOrder(this.root);
    }
    private void preOrder(TNode<T> tempRoot){
    if(tempRoot!=null){
        System.out.println(tempRoot.value);
        preOrder(tempRoot.left);
        preOrder(tempRoot.right);
        }
    }
    public void postOrder(){
    preOrder(this.root);
    }
    private void postOrder(TNode<T> tempRoot){
    if(tempRoot!=null){
        preOrder(tempRoot.left);
        preOrder(tempRoot.right);
        System.out.println(tempRoot.value);
        }
    }
    public void inOrder(){
    preOrder(this.root);
    }
    private void inOrder(TNode<T> tempRoot){
    if(tempRoot!=null){
        preOrder(tempRoot.left);
        System.out.println(tempRoot.value);
        preOrder(tempRoot.right);
        }
    }
    public boolean search(T val){
        TNode<T> iterator=root;
        while(iterator!=null){
            if(val.compareTo(iterator.value)>0)
                iterator=iterator.right;
            else if(val.compareTo(iterator.value)<0)
                iterator=iterator.left;
            else
                return true;
       }
     return false;
    }
    public boolean searchRecursive(T val){
     return searchRecursive(this.root,val);
    }
    private boolean searchRecursive(TNode<T> tempRoot,T val){
     if(tempRoot==null)
         return false;
     else{
         if(tempRoot.value.compareTo(val)==0)
             return true;
         else if (tempRoot.value.compareTo(val)>0)
             return searchRecursive(root.left,val);
         else 
             return searchRecursive(root.right,val);
     }
    }
     public TNode<T> findParent(T val){
     if(!search(val))
         return null;
     else if (root!=null&&root.value.compareTo(val)==0)
         return null;
     TNode<T> iterator=root,parent=root;
     while(iterator.value.compareTo(val)!=0){
         parent=iterator;
         if(iterator.value.compareTo(val)<0)
             iterator=iterator.left;
         else 
             iterator=iterator.right;
     }
     return parent;
    }
}
