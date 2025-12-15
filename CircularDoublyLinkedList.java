/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

/**
 *
 * @author ghadh
 */
public class CircularDoublyLinkedList<E> {

    private Node<E> tail = null; // ط§ظ„ط°ظٹظ„
    private Node<E> curr = null; // ط§ظ„ظ…ط¤ط´ط± ط§ظ„ط­ط§ظ„ظٹ (ظ„ظ„طھظ†ظ‚ظ„)
    private int size = 0;        // ط¹ط¯ط¯ ط§ظ„ط¹ظ†ط§طµط±

    public CircularDoublyLinkedList() {
        // Constructor ظپط§ط±ط؛
    }

    // --- ط¯ظˆط§ظ„ ط§ظ„ظˆطµظˆظ„ ظˆط§ظ„ظ…ط³ط§ط¹ط¯ط© ---
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E first() {
        if (isEmpty()) {
            return null;
        }
        return tail.getNext().getElement(); // ط§ظ„ط±ط£ط³
    }

    public E last() {
        if (isEmpty()) {
            return null;
        }
        return tail.getElement(); // ط§ظ„ط°ظٹظ„
    }

    // --- ط¯ظˆط§ظ„ ط§ظ„ط¯ظˆط±ط§ظ† (Rotate) ---
    // ظٹط­ط±ظƒ ط§ظ„ط°ظٹظ„ ط®ط·ظˆط© ظ„ظ„ط£ظ…ط§ظ… (ط¨ط§طھط¬ط§ظ‡ ط¹ظ‚ط§ط±ط¨ ط§ظ„ط³ط§ط¹ط©)
    public void rotate() {
        if (tail != null) {
            tail = tail.getNext();
        }
    }

    // ظٹط­ط±ظƒ ط§ظ„ط°ظٹظ„ ط®ط·ظˆط© ظ„ظ„ط®ظ„ظپ (ط¹ظƒط³ ط¹ظ‚ط§ط±ط¨ ط§ظ„ط³ط§ط¹ط©) - (طھظ…طھ ط¥ط¹ط§ط¯طھظ‡ط§ ط¨ظ†ط§ط،ظ‹ ط¹ظ„ظ‰ ط·ظ„ط¨ظƒ)
    public void rotateBack() {
        if (tail != null) {
            tail = tail.getPrev();
        }
    }

    // --- ط¯ظˆط§ظ„ ط§ظ„طھظ†ظ‚ظ„ (Navigation) ---
    public void moveToStart() {
        if (isEmpty()) {
            curr = null;
        } else {
            curr = tail.getNext(); // ظٹط¨ط¯ط£ ظ…ظ† ط§ظ„ط±ط£ط³
        }
    }

    public void moveToEnd() {
        curr = tail;
    }

    public void next() {
        if (curr != null) {
            curr = curr.getNext();
        }
    }

    public void prev() {
        if (curr != null) {
            curr = curr.getPrev();
        }
    }

    public E getValue() {
        if (curr == null) {
            return null;
        }
        return curr.getElement();
    }

    // --- ط§ظ„ط¯ظˆط§ظ„ ط§ظ„ظ…ط³ط§ط¹ط¯ط© ط§ظ„ط¯ط§ط®ظ„ظٹط© (Helper Methods) ---
    // ط¥ط¶ط§ظپط© ط¹ظ‚ط¯ط© ط¬ط¯ظٹط¯ط© ط¨ظٹظ† ط¹ظ‚ط¯طھظٹظ† ظ…ظˆط¬ظˆط¯طھظٹظ†
    private void addBetween(E e, Node<E> predecessor, Node<E> successor) {
        Node<E> newest = new Node<>(e, predecessor, successor);
        predecessor.setNext(newest);
        successor.setPrev(newest);
        size++;
    }

    // ط­ط°ظپ ط¹ظ‚ط¯ط© ظ…ظˆط¬ظˆط¯ط© ط¨ظٹظ† ط¹ظ‚ط¯طھظٹظ†
    private E removeBetween(Node<E> node) {
        Node<E> predecessor = node.getPrev();
        Node<E> successor = node.getNext();

        predecessor.setNext(successor);
        successor.setPrev(predecessor);
        size--;

        // ط¥ط°ط§ ظƒط§ظ† ط§ظ„ظ…ط¤ط´ط± ط§ظ„ط­ط§ظ„ظٹ ظٹظ‚ظپ ط¹ظ„ظ‰ ط§ظ„ط¹ظ†طµط± ط§ظ„ظ…ط­ط°ظˆظپطŒ ظ†ط­ط±ظƒظ‡ ظ„ظ„طھط§ظ„ظٹ
        if (curr == node) {
            curr = successor;
        }

        return node.getElement();
    }

    // --- ط¯ظˆط§ظ„ ط§ظ„ط¥ط¶ط§ظپط© (Add) ---
    public void addFirst(E e) {
        if (size == 0) {
            tail = new Node<>(e);
            tail.setNext(tail);
            tail.setPrev(tail);
            size++;
        } else {
            addBetween(e, tail, tail.getNext());
        }
    }

    public void addLast(E e) {
        addFirst(e);
        tail = tail.getNext(); // rotate
    }

    // ط¥ط¶ط§ظپط© ظپظٹ ظ…ظˆظ‚ط¹ ظ…ط­ط¯ط¯ (Index)
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            System.out.println("Invalid Index");
            return;
        }

        if (index == 0) {
            addFirst(element);
        } else if (index == size) {
            addLast(element);
        } else {
            // ظ†طھط­ط±ظƒ ظ„ظ„ط¹ظ‚ط¯ط© ط§ظ„طھظٹ طھط³ط¨ظ‚ ط§ظ„ظ…ظˆظ‚ط¹ ط§ظ„ظ…ط·ظ„ظˆط¨
            Node<E> temp = tail.getNext(); // ظ†ط¨ط¯ط£ ظ…ظ† ط§ظ„ط±ط£ط³
            for (int i = 0; i < index - 1; i++) {
                temp = temp.getNext();
            }
            // ظ†ط¶ظٹظپ ط¨ظٹظ† temp ظˆ temp.getNext()
            addBetween(element, temp, temp.getNext());
        }
    }

    // --- ط¯ظˆط§ظ„ ط§ظ„ط­ط°ظپ (Remove) ---
    public E removeFirst() {
        if (isEmpty()) {
            return null;
        }

        Node<E> head = tail.getNext();
        if (head == tail) { // ط¹ظ†طµط± ظˆط­ظٹط¯
            tail = null;
            size--;
            return head.getElement();
        }
        return removeBetween(head);
    }

    public E removeLast() {
        if (isEmpty()) {
            return null;
        }

        Node<E> oldTail = tail;
        if (oldTail == oldTail.getNext()) { // ط¹ظ†طµط± ظˆط­ظٹط¯
            tail = null;
            size--;
            return oldTail.getElement();
        }

        // ظ†ط±ط¬ط¹ ط§ظ„ط°ظٹظ„ ط®ط·ظˆط© ظ„ظ„ط®ظ„ظپ ط«ظ… ظ†ط­ط°ظپ ط§ظ„ط¹ظ†طµط± ط§ظ„ط°ظٹ ظƒط§ظ† ط°ظٹظ„ط§ظ‹
        rotateBack();
        return removeBetween(oldTail);
    }

    // ط­ط°ظپ ظ…ظ† ظ…ظˆظ‚ط¹ ظ…ط­ط¯ط¯ (Index) - (طھظ…طھ ط¥ط¶ط§ظپطھظ‡ط§ ط¨ظ†ط§ط،ظ‹ ط¹ظ„ظ‰ ط·ظ„ط¨ظƒ)
    public E remove(int index) {
        if (index < 0 || index >= size) { // طھط£ظƒط¯ ط£ظ† ط§ظ„ط§ظ†ط¯ظƒط³ طµط§ظ„ط­
            System.out.println("Invalid Index");
            return null;
        }

        if (index == 0) {
            return removeFirst();
        } else if (index == size - 1) {
            return removeLast();
        } else {
            // ظ†طھط­ط±ظƒ ظ„ظ„ط¹ظ‚ط¯ط© ط§ظ„ظ…ط·ظ„ظˆط¨ط© ظ„ظ„ط­ط°ظپ
            Node<E> target = tail.getNext(); // ظ†ط¨ط¯ط£ ظ…ظ† ط§ظ„ط±ط£ط³
            for (int i = 0; i < index; i++) {
                target = target.getNext();
            }
            // ظ†ط­ط°ظپ ط§ظ„ط¹ظ‚ط¯ط© ط§ظ„ظ…ط³طھظ‡ط¯ظپط© ط¨ط§ط³طھط®ط¯ط§ظ… removeBetween
            return removeBetween(target);
        }
    }

    // --- ط§ظ„ط·ط¨ط§ط¹ط© ظˆط§ظ„ط¨ط­ط« ---
    public void print() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        Node<E> temp = tail.getNext();
        do {
            if (temp == tail) {
                System.out.print(temp.getElement());
            } else {
                System.out.print(temp.getElement() + " <-> ");
            }
            temp = temp.getNext();
        } while (temp != tail.getNext());
        System.out.println();
    }

    public void printFromTo(int from, int to) {
        if (isEmpty() || from > to || from < 1 || to > size) {
            return;
        }

        Node<E> temp = tail.getNext();
        int count = 1;

        do {
            if (count >= from && count <= to) {
                System.out.println("Pos " + count + ": " + temp.getElement());
            }
            temp = temp.getNext();
            count++;
        } while (count <= to && temp != tail.getNext());
    }

    // ط§ظ„ط¨ط­ط«
    public boolean search(E value) {
        if (isEmpty()) {
            return false;
        }

        Node<E> currSearch = tail.getNext();
        do {
            if (currSearch.getElement().equals(value)) {
                return true;
            }
            currSearch = currSearch.getNext();
        } while (currSearch != tail.getNext());

        return false;
    }
}
