package com.sandeep.java_dsa.NeetCode150;

import com.sandeep.java_dsa.NeetCode150.Model.TreeNode;
import com.sun.source.tree.Tree;

import java.util.LinkedList;
import java.util.Queue;

public class P60_SerializeAndDeserializeBinaryTree {

        Character delimiter = '#';
        Character nulls = 'N';


    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder encode = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        encode.append(root.val).append(delimiter);
        while (!queue.isEmpty()){
                TreeNode node = queue.poll();
                if(node.left!=null){
                    encode.append(node.left.val).append(delimiter);
                    queue.add(node.left);
                }else{
                    encode.append(nulls).append(delimiter);
                }

                if(node.right!=null){
                    encode.append(node.right.val).append(delimiter);
                    queue.add(node.right);
                }else{
                    encode.append(nulls).append(delimiter);
                }
        }
        return encode.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        TreeNode dummy = new TreeNode(0);
        TreeNode curr=dummy;
        int i=0, j=0;
        boolean isleft=false;
        Queue<TreeNode> q = new LinkedList<>();
        while (j<data.length()){
            while (data.charAt(j)!=delimiter){
                j++;
            }
            String temp = data.substring(i,j);
            TreeNode newNode;
            if(temp.charAt(0)==nulls){
                newNode=null;
            }else{
                newNode = new TreeNode(Integer.parseInt(temp));
                q.add(newNode);
            }
            if(isleft){
                curr.left=newNode;
                isleft=false;
            }else{
                curr.right=newNode;
                curr=q.poll();
                isleft=true;
            }
            i=j+1;
            j=i;
        }
        return dummy.right;
    }

    public static void main(String[] args) {

        P60_SerializeAndDeserializeBinaryTree codec = new P60_SerializeAndDeserializeBinaryTree();

        // Test Case 1: Complete Binary Tree
        //          1
        //        /   \
        //       2     3
        //            / \
        //           4   5

        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.right.left = new TreeNode(4);
        root1.right.right = new TreeNode(5);

        // Test Case 2: Left-skewed tree
        //          1
        //         /
        //        2
        //       /
        //      3

        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.left.left = new TreeNode(3);

        // Test Case 3: Right-skewed tree
        //     1
        //      \
        //       2
        //        \
        //         3

        TreeNode root3 = new TreeNode(1);
        root3.right = new TreeNode(2);
        root3.right.right = new TreeNode(3);

        // Test Case 4: Single node
        TreeNode root4 = new TreeNode(10);

        // Test Case 5: Empty tree
        TreeNode root5 = null;

        // Test Case 6: Tree with negative values
        //          -1
        //         /  \
        //       -2    3

        TreeNode root6 = new TreeNode(-1);
        root6.left = new TreeNode(-2);
        root6.right = new TreeNode(3);

        // Test Case 7: Tree with missing intermediate children
        //          1
        //         / \
        //        2   3
        //           /
        //          4

        TreeNode root7 = new TreeNode(1);
        root7.left = new TreeNode(2);
        root7.right = new TreeNode(3);
        root7.right.left = new TreeNode(4);


        // Execute test cases

//        TreeNode[] testCases = {
//                root1, root2, root3, root4, root5, root6, root7
//        };
        TreeNode[] testCases = {
                root1
        };

        String[] descriptions = {
                "Complete Binary Tree",
                "Left-skewed Tree",
                "Right-skewed Tree",
                "Single Node",
                "Empty Tree",
                "Negative Values",
                "Missing Intermediate Children"
        };

        for (int i = 0; i < testCases.length; i++) {

            System.out.println("\n========== Test Case " + (i + 1)
                    + ": " + descriptions[i] + " ==========");

            String serialized = codec.serialize(testCases[i]);

            System.out.println("Serialized: " + serialized);

            TreeNode deserialized = codec.deserialize(serialized);

            String reserialized = codec.serialize(deserialized);

            System.out.println("Expected:   " + serialized);
            System.out.println("Actual:     " + reserialized);

            System.out.println("Passed:     " + serialized.equals(reserialized));
//            TreeNode.printTree(deserialized);

        }

    }
}
