package ui;

import model.Achievement;
import structures.BinarySearchTree;
import structures.Node;

public class Main {
    public static void main(String[] args){

        BinarySearchTree bst = new BinarySearchTree<Achievement>();
        Node<Achievement> achievement = new Node<Achievement>(new Achievement("123"));
        Node<Achievement> achievement2 = new Node<Achievement>(new Achievement("12345"));
        Node<Achievement> achievement3 = new Node<Achievement>(new Achievement("12"));
        Node<Achievement> achievement4 = new Node<Achievement>(new Achievement("1234"));
        Node<Achievement> achievement5 = new Node<Achievement>(new Achievement("123456"));
        Node<Achievement> achievement6 = new Node<Achievement>(new Achievement("1"));
        Node<Achievement> achievement7 = new Node<Achievement>(new Achievement("1234567"));
        bst.addNode(bst.getRoot(), achievement);
        bst.addNode(bst.getRoot(),achievement2);
        bst.addNode(bst.getRoot(),achievement3);
        bst.addNode(bst.getRoot(),achievement4);
        bst.addNode(bst.getRoot(),achievement5);
        bst.addNode(bst.getRoot(),achievement6);
        bst.addNode(bst.getRoot(),achievement7);
        bst.searchNode(bst.getRoot(), achievement2);
        bst.searchNode(bst.getRoot(), achievement3);
        bst.removeNode(achievement3);

    }
}
