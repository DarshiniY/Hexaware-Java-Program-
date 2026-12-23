
package com.ecommerce;

public class Task1BinarySearchTree {

    ProductCategory root;

    public void insert(String categoryName) {

        root = insertNode(root, categoryName);
    }

    public ProductCategory insertNode(
            ProductCategory current, String categoryName) {

        if (current == null) {
            return new ProductCategory(categoryName);
        }

        int comparison = categoryName.compareToIgnoreCase(
                current.categoryName);

        if (comparison < 0) {

            current.left = insertNode(
                    current.left, categoryName);

        }

        else if (comparison > 0) {

            current.right = insertNode(
                    current.right, categoryName);

        }

        return current;
    }

    public boolean search(String categoryName) {

        return searchNode(root, categoryName);
    }

    public boolean searchNode(
            ProductCategory current, String categoryName) {

        if (current == null) {
            return false;
        }

        int comparison = categoryName.compareToIgnoreCase(
                current.categoryName);

        if (comparison == 0) {
            return true;
        }

        if (comparison < 0) {
            return searchNode(current.left, categoryName);
        }

        return searchNode(current.right, categoryName);
    }

    public void inorder(ProductCategory node) {

        if (node != null) {

            inorder(node.left);

            System.out.print(node.categoryName + " ");

            inorder(node.right);
        }
    }

    public void preorder(ProductCategory node) {

        if (node != null) {

            System.out.print(node.categoryName + " ");

            preorder(node.left);

            preorder(node.right);
        }
    }

    public void postorder(ProductCategory node) {

        if (node != null) {

            postorder(node.left);

            postorder(node.right);

            System.out.print(node.categoryName + " ");
        }
    }

    public static void main(String[] args) {

        Task1BinarySearchTree bst =
                new Task1BinarySearchTree();

        String[] categories = {
            "Electronics",
            "Clothing",
            "Books",
            "Footwear",
            "Groceries",
            "Furniture",
            "Mobiles",
            "Beauty",
            "Computers",
            "Home Appliances",
            "Sports",
            "Toys",
            "Watches",
            "Jewellery",
            "Stationery"
        };

        System.out.println("===== INSERTING CATEGORIES =====");

        for (String category : categories) {

            bst.insert(category);

            System.out.println(
                    "Inserted: " + category);
        }

        System.out.println("\n===== INORDER TRAVERSAL =====");

        bst.inorder(bst.root);

        System.out.println("\n\n===== PREORDER TRAVERSAL =====");

        bst.preorder(bst.root);

        System.out.println("\n\n===== POSTORDER TRAVERSAL =====");

        bst.postorder(bst.root);

        System.out.println("\n\n===== CATEGORY SEARCH =====");

        String searchCategory = "Mobiles";

        if (bst.search(searchCategory)) {

            System.out.println(
                    searchCategory + " category found.");

        } else {

            System.out.println(
                    searchCategory + " category not found.");
        }

        searchCategory = "Medicines";

        if (bst.search(searchCategory)) {

            System.out.println(
                    searchCategory + " category found.");

        } else {

            System.out.println(
                    searchCategory + " category not found.");
        }
    }
}

//Output:
//	
//	===== INSERTING CATEGORIES =====
//	Inserted: Electronics
//	Inserted: Clothing
//	Inserted: Books
//	Inserted: Footwear
//	Inserted: Groceries
//	Inserted: Furniture
//	Inserted: Mobiles
//	Inserted: Beauty
//	Inserted: Computers
//	Inserted: Home Appliances
//	Inserted: Sports
//	Inserted: Toys
//	Inserted: Watches
//	Inserted: Jewellery
//	Inserted: Stationery
//
//	===== INORDER TRAVERSAL =====
//	Beauty Books Clothing Computers Electronics Footwear Furniture Groceries Home Appliances Jewellery Mobiles Sports Stationery Toys Watches 
//
//	===== PREORDER TRAVERSAL =====
//	Electronics Clothing Books Beauty Computers Footwear Groceries Furniture Mobiles Home Appliances Jewellery Sports Toys Stationery Watches 
//
//	===== POSTORDER TRAVERSAL =====
//	Beauty Books Computers Clothing Furniture Jewellery Home Appliances Stationery Watches Toys Sports Mobiles Groceries Footwear Electronics 
//
//	===== CATEGORY SEARCH =====
//	Mobiles category found.
//	Medicines category not found.
