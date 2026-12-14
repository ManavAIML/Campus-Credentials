import java.util.Scanner;

class Node10 {
    int data;
    Node10 next;

    Node10(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Doubly {
    static Node10 start = null;
    static void insertAtFirstNode(int data) {
        Node10 newNode = new Node10(data);
        if (start == null) {
            start = newNode;
        } else {
            newNode.next = start;
            start = newNode;
        }
    }

    static void display() {
        Node10 temp = start;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        insertAtFirstNode(10);
        insertAtFirstNode(20);
        insertAtFirstNode(30);

        display();
    }
}