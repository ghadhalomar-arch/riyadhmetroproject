/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

/**
 *
 * @author ghadh
 */
public class QNode <E>{
    
    public E data;
    public QNode<E> next;


    public QNode(E data, QNode<E> next) {
        this.data = data;
        this.next = next;
    }

   
}
