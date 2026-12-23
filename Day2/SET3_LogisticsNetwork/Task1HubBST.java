
package com.logistics;

public class Task1HubBST {

    static class Node {

        int hubCode;
        Node left;
        Node right;

        Node(int hubCode) {
            this.hubCode = hubCode;
        }
    }

    Node root;

    void insert(int hubCode) {
        root = insertNode(root, hubCode);
    }

    Node insertNode(Node current, int hubCode) {

        if (current == null) {
            return new Node(hubCode);
        }

        if (hubCode < current.hubCode) {
            current.left = insertNode(current.left, hubCode);
        } else if (hubCode > current.hubCode) {
            current.right = insertNode(current.right, hubCode);
        }

        return current;
    }

    boolean search(int hubCode) {
        return searchNode(root, hubCode);
    }

    boolean searchNode(Node current, int hubCode) {

        if (current == null) {
            return false;
        }

        if (current.hubCode == hubCode) {
            return true;
        }

        if (hubCode < current.hubCode) {
            return searchNode(current.left, hubCode);
        }

        return searchNode(current.right, hubCode);
    }

    int height(Node node) {

        if (node == null) {
            return -1;
        }

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    void inorder(Node node) {

        if (node != null) {
            inorder(node.left);
            System.out.print(node.hubCode + " ");
            inorder(node.right);
        }
    }

    public static void main(String[] args) {

        Task1HubBST bst = new Task1HubBST();

        int[] hubCodes = {
            50, 30, 70, 20, 40, 60, 80
        };

        System.out.println("===== INSERTING HUB CODES =====");

        for (int hubCode : hubCodes) {
            bst.insert(hubCode);
            System.out.println("Inserted hub: " + hubCode);
        }

        System.out.println("\n===== DUPLICATE HUB TEST =====");

        bst.insert(50);
        System.out.println("Duplicate hub 50 ignored.");

        System.out.println("\n===== INORDER TRAVERSAL =====");

        bst.inorder(bst.root);

        System.out.println("\n\n===== HUB SEARCH =====");

        int searchCode = 60;

        if (bst.search(searchCode)) {
            System.out.println("Hub " + searchCode + " found.");
        } else {
            System.out.println("Hub " + searchCode + " not found.");
        }

        searchCode = 90;

        if (bst.search(searchCode)) {
            System.out.println("Hub " + searchCode + " found.");
        } else {
            System.out.println("Hub " + searchCode + " not found.");
        }

        System.out.println("\n===== TREE HEIGHT =====");

        System.out.println("Height: " + bst.height(bst.root));

        System.out.println("\n===== EMPTY TREE TEST =====");

        Task1HubBST emptyBST = new Task1HubBST();

        System.out.println(
                "Empty tree height: " + emptyBST.height(emptyBST.root)
        );

        System.out.println(
                "Search in empty tree: " + emptyBST.search(50)
        );

        System.out.println("\n===== SORTED INPUT TEST =====");

        Task1HubBST sortedBST = new Task1HubBST();

        int[] sortedCodes = {
            10, 20, 30, 40, 50
        };

        for (int hubCode : sortedCodes) {
            sortedBST.insert(hubCode);
        }

        System.out.println(
                "Height of sorted-input tree: "
                + sortedBST.height(sortedBST.root)
        );

        System.out.println("Sorted-input tree traversal:");

        sortedBST.inorder(sortedBST.root);
        System.out.println();
    }
}

//Output:
//	
//	===== INSERTING HUB CODES =====
//	Inserted hub: 50
//	Inserted hub: 30
//	Inserted hub: 70
//	Inserted hub: 20
//	Inserted hub: 40
//	Inserted hub: 60
//	Inserted hub: 80
//
//	===== DUPLICATE HUB TEST =====
//	Duplicate hub 50 ignored.
//
//	===== INORDER TRAVERSAL =====
//	20 30 40 50 60 70 80 
//
//	===== HUB SEARCH =====
//	Hub 60 found.
//	Hub 90 not found.
//
//	===== TREE HEIGHT =====
//	Height: 2
//
//	===== EMPTY TREE TEST =====
//	Empty tree height: -1
//	Search in empty tree: false
//
//	===== SORTED INPUT TEST =====
//	Height of sorted-input tree: 4
//	Sorted-input tree traversal:
//	10 20 30 40 50 
