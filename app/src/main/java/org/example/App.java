package org.example;

public class App {

    public static void main(String[] args) {

    Squirrel cheeks = new Squirrel("Cheeks");
    Node nodeOne = new Node(cheeks);
 
    Squirrel squeaks = new Squirrel("Squeaks");
    Node nodeTwo = new Node(squeaks);
 
    Squirrel fluffybutt = new Squirrel("Mr. Fluffy Butt");
    Node nodeThree = new Node(fluffybutt);
 
    nodeOne.setLeft(nodeTwo);
    nodeOne.setRight(nodeThree);
 
    Node left = nodeOne.left(); // This should retrieve the left node
    Node right = nodeOne.right(); // This should retrieve the right node

    System.out.println(left.getSquirrel().getName());
    System.out.println(right.getSquirrel().getName()); //if this prints out we good.
    }
}