package com.insurance;

public class Task1ClaimBST {

    Claim root;

    public void insert(int claimId) {
        root = insertNode(root, claimId);
    }

    public Claim insertNode(Claim current, int claimId) {

        if (current == null) {
            return new Claim(claimId);
        }

        if (claimId < current.claimId) {
            current.left = insertNode(current.left, claimId);
        } else if (claimId > current.claimId) {
            current.right = insertNode(current.right, claimId);
        }

        return current;
    }

    public boolean search(int claimId) {
        return searchNode(root, claimId);
    }

    public boolean searchNode(Claim current, int claimId) {

        if (current == null) {
            return false;
        }

        if (claimId == current.claimId) {
            return true;
        }

        if (claimId < current.claimId) {
            return searchNode(current.left, claimId);
        }

        return searchNode(current.right, claimId);
    }

    public void inorder(Claim node) {

        if (node != null) {
            inorder(node.left);
            System.out.print(node.claimId + " ");
            inorder(node.right);
        }
    }

    public void preorder(Claim node) {

        if (node != null) {
            System.out.print(node.claimId + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    public void postorder(Claim node) {

        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.claimId + " ");
        }
    }

    public static void main(String[] args) {

        Task1ClaimBST bst = new Task1ClaimBST();

        int[] claimIds = {
            105, 102, 108, 101, 104,
            107, 110, 103, 106, 109
        };

        System.out.println("===== INSERTING CLAIM IDS =====");

        for (int claimId : claimIds) {
            bst.insert(claimId);
            System.out.println("Inserted: " + claimId);
        }

        System.out.println("\n===== INSERTING DUPLICATE =====");

        bst.insert(105);
        System.out.println("Duplicate claim ID 105 ignored.");

        System.out.println("\n===== INORDER TRAVERSAL =====");

        bst.inorder(bst.root);

        System.out.println("\n\n===== PREORDER TRAVERSAL =====");

        bst.preorder(bst.root);

        System.out.println("\n\n===== POSTORDER TRAVERSAL =====");

        bst.postorder(bst.root);

        System.out.println("\n\n===== CLAIM SEARCH =====");

        int searchId = 107;

        if (bst.search(searchId)) {
            System.out.println("Claim " + searchId + " found.");
        } else {
            System.out.println("Claim " + searchId + " not found.");
        }

        searchId = 120;

        if (bst.search(searchId)) {
            System.out.println("Claim " + searchId + " found.");
        } else {
            System.out.println("Claim " + searchId + " not found.");
        }

        System.out.println("\n===== EMPTY TREE TEST =====");

        Task1ClaimBST emptyBST = new Task1ClaimBST();

        if (emptyBST.search(100)) {
            System.out.println("Claim found.");
        } else {
            System.out.println("Empty tree: no claims available.");
        }

        System.out.println("\n===== EMPTY INPUT TEST =====");

        int[] emptyClaims = {};

        if (emptyClaims.length == 0) {
            System.out.println("No claim IDs provided.");
        }

        System.out.println("Inorder of empty tree:");

        emptyBST.inorder(emptyBST.root);

        System.out.println("\nEmpty traversal completed.");
    }
}

//Output:
//	
//	===== INSERTING CLAIM IDS =====
//	Inserted: 105
//	Inserted: 102
//	Inserted: 108
//	Inserted: 101
//	Inserted: 104
//	Inserted: 107
//	Inserted: 110
//	Inserted: 103
//	Inserted: 106
//	Inserted: 109
//
//	===== INSERTING DUPLICATE =====
//	Duplicate claim ID 105 ignored.
//
//	===== INORDER TRAVERSAL =====
//	101 102 103 104 105 106 107 108 109 110 
//
//	===== PREORDER TRAVERSAL =====
//	105 102 101 104 103 108 107 106 110 109 
//
//	===== POSTORDER TRAVERSAL =====
//	101 103 104 102 106 107 109 110 108 105 
//
//	===== CLAIM SEARCH =====
//	Claim 107 found.
//	Claim 120 not found.
//
//	===== EMPTY TREE TEST =====
//	Empty tree: no claims available.
//
//	===== EMPTY INPUT TEST =====
//	No claim IDs provided.
//	Inorder of empty tree:
//
//	Empty traversal completed.