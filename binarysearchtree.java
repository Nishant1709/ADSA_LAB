import java.util.Scanner;
import java.util.*;
     class node {
        int data;
        node left;
        node right;

        node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;

        }
    }

     class bst {
         node root;

         bst() {
             root = null;
         }

         node insert(node root, int data) {

             if (root == null) {
                 return new node(data);
             }
             if (data == root.data) {
                 System.out.println("duplicate key not allowed");
                 return root;
             }
             if (data < root.data) {
                 root.left = insert(root.left, data);
                 return root;
             } else { //data>root.data
                 root.right = insert(root.right, data);
                 return root;
             }
         }

         void inorder(node root) {
             if (root != null) {
                 inorder(root.left);
                 System.out.println(root.data);
                 inorder(root.right);
             }
         }

         void preorder(node root) {
             if (root != null) {
                 System.out.println(root.data);
                 preorder(root.left);
                 preorder(root.right);
             }
         }

         void postorder(node root) {
             if (root != null) {
                 postorder(root.left);
                 postorder(root.right);
                 System.out.println(root.data);
             }
         }

         void search(node root, int key) {
             if (root == null) {
                 System.out.println("tree is empty");
                 return;
             }
             node temp = root;
             while (temp != null) {
                 if (key == temp.data) {
                     System.out.println("key found");
                     return;
                 } else if (key < temp.data) {
                     temp = temp.left;
                 } else {
                     temp = temp.right;
                 }
             }
             System.out.println("data not found");
         }

         node delete(node root, int key) {
             if (root == null) return null;

             if (key < root.data) {
                 root.left = delete(root.left, key);
             }
             else if (key > root.data) {
                 root.right = delete(root.right, key);
             }
             else {
                 // CASE 1 & 2: one child or no child
                 if (root.left == null)
                     return root.right;
                 else if (root.right == null)
                     return root.left;

                 // CASE 3: two children
                 node succ = root.right;
                 while (succ.left != null)
                     succ = succ.left;

                 root.data = succ.data;
                 root.right = delete(root.right, succ.data);
             }
             return root;
         }
         int height(node root){
             if(root == null){
                return 0;
             }
             int lht = height(root.left);
             int rht= height(root.right);
            if(lht >rht){
                return lht+1;
            }
            else{
                return rht+1;
            }
         }
         node copy(node root){
             if(root == null){
                 return null;
             }
             node temp = new node(root.data);
             temp.left = copy(root.left);
             temp.right= copy(root.right);
             return temp;
         }
         void mirrorimage(node root){
             if(root == null){
                 return;
             }
             node temp = root.left;
             root.left = root.right;
             root.right = temp;
             mirrorimage(root.left);
             mirrorimage(root.right);
         }
         void displayparentwithchild(node root ){
             if(root == null){
                 return;
             }
             if(root.left !=null || root.right!= null){
                 System.out.println("parent node " +root.data);
             }
             if(root.left != null){
                 System.out.println("left child of node=" +root.left.data);
             }
             else{
                 System.out.println("left child is null");
             }
             if(root.right != null){
                 System.out.println("left child of node=" +root.right.data);
             }
             else{
                 System.out.println("right child is null");
             }
             displayparentwithchild(root.left);
             displayparentwithchild(root.right);
         }
void displayleaf(node root){
             if(root == null){
                 return;
             }
             if(root.left ==null && root.right==null){
                 System.out.println("leaf node =" +root.data);
                 return;
             }
             displayleaf(root.left);
              displayleaf(root.right);
                   }
   void displaylevel(node root) {
       if (root == null) {
           return;
       }
       Queue<node> q = new ArrayDeque<>();
       q.add(root);
       while (!q.isEmpty()) {
           node temp = q.poll();
           System.out.println(temp.data + " ");
           if (temp.left != null) {
               q.add(temp.left);
           }
           if (temp.right != null) {
               q.add(temp.right);
           }
       }
   }

  }
public class binarysearchtree {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        bst tree = new bst();
        int choice;
        do {

       System.out.println(" function that you want to perform");
        System.out.println("1.insert data");
        System.out.println("2.inorder");
        System.out.println("3.preorder");
        System.out.println("4.postorder");
        System.out.println("5.search");
        System.out.println("6.delete");
            System.out.println("7.depth of tree");
            System.out.println("8.mirror image");
            System.out.println("9.copy that tree");
            System.out.println("10.parent node with their child node");
            System.out.println("11.all leaf node of the tree");
            System.out.println("12.level order traversal");

        System.out.println("enter the choice");
        choice= sc.nextInt();

        switch (choice){
            case 1:
                System.out.println("enter the value");
                int data = sc.nextInt();
                 tree.root = tree.insert(tree.root,data);
                 break;
            case 2:
                System.out.println("inorder");
                tree.inorder(tree.root);
                break;
            case 3:
                System.out.println("preorder");
                tree.preorder(tree.root);
                break;
            case 4:
                System.out.println("postorder");
                tree.postorder(tree.root);
                break;
            case 5:
                System.out.println("enter the number you want to search");
                int key = sc.nextInt();
                tree.search(tree.root,key);
                break;
            case 6:
                System.out.println("data you want to delete");
                int num = sc.nextInt();
                tree.delete(tree.root,num);
                break;
            case 7:
                System.out.println("DISPLAY DEPTH OF TREE");
                System.out.println("Height = " + tree.height(tree.root));
                break;
            case 8:
                System.out.println("mirror image of the tree");
                tree.mirrorimage(tree.root);
                break;
            case 9:
                node copiedTree = tree.copy(tree.root);
                System.out.println("Tree copied successfully");
                break;
            case 10:
                System.out.println("display parent node with child");
                tree.displayparentwithchild(tree.root);
                break;
            case 11:
                System.out.println("all the leaf node of tree");
                tree.displayleaf(tree.root);
                break;
            case 12:
                System.out.println("level order traversal");
                tree.displaylevel(tree.root);
                break;
            default:
                System.out.println("enter the correct value");
        }
        }while(choice != 0);

    }
}
