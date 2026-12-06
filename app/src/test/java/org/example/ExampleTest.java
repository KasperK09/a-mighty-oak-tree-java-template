package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExampleTest {

     @Test
    public void testChildrenInitiallyNull() {

        Node root = new Node(new Squirrel("Cheeks"));

        assertNull(root.left());
        assertNull(root.right());
    }
    
    @Test
    public void testCreateNode() {

        Squirrel cheeks = new Squirrel("Cheeks");
        Node node = new Node(cheeks);

        assertEquals("Cheeks", node.getSquirrel().getName());
    }

    @Test
    public void testSetLeft() {

        Node root = new Node(new Squirrel("Cheeks"));
        Node left = new Node(new Squirrel("Squeaks"));

        root.setLeft(left);

        assertEquals("Squeaks", root.left().getSquirrel().getName());
    }

    @Test
    public void testSetRight() {

        Node root = new Node(new Squirrel("Cheeks"));
        Node right = new Node(new Squirrel("Mr. Fluffy Butt"));

        root.setRight(right);

        assertEquals("Mr. Fluffy Butt", root.right().getSquirrel().getName());
    }

    @Test
    public void testSetBothChildren() {

        Node root = new Node(new Squirrel("Cheeks"));
        Node left = new Node(new Squirrel("Squeaks"));
        Node right = new Node(new Squirrel("Mr. Fluffy Butt"));

        root.setLeft(left);
        root.setRight(right);

        assertEquals("Squeaks", root.left().getSquirrel().getName());
        assertEquals("Mr. Fluffy Butt", root.right().getSquirrel().getName());
    }


    @Test
    public void testMultipleLevels() {

        Node root = new Node(new Squirrel("Cheeks"));
        Node left = new Node(new Squirrel("Squeaks"));
        Node right = new Node(new Squirrel("Mr. Fluffy Butt"));
        Node anotherNode = new Node(new Squirrel("Nutty"));

        root.setLeft(left);
        root.setRight(right);
        left.setLeft(anotherNode);

        assertEquals("Nutty", root.left().left().getSquirrel().getName());
    }
}
