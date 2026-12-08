package com.sandeep.java_dsa.NeetCode150;

import com.sandeep.java_dsa.NeetCode150.Model.TreeNode;
import com.sandeep.java_dsa.Solution;

public class P59_BinaryTreeMaximumPathSum {
    private int dfs(TreeNode root, int[] res){
        if(root==null) return 0;

        int lmax = dfs(root.left, res);
        int rmax = dfs(root.right, res);
        lmax = Math.max(lmax,0);
        rmax = Math.max(rmax,0);

        // checking if without split we get the max sum
        res[0] = Math.max(res[0], lmax+rmax+root.val);

        //returning values without split
        return root.val + Math.max(lmax, rmax);
    }

    private int maxPathSum(TreeNode root) {
        int[] res = new int[]{root.val};
        dfs(root,res);
        return res[0];
    }

    public static void main(String[] args) {

        P59_BinaryTreeMaximumPathSum solution = new P59_BinaryTreeMaximumPathSum();

        // Test Case 1
        //          1
        //        /   \
        //       2     3

        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);

        // Test Case 2
        //         -10
        //         / \
        //        9   20
        //           /  \
        //          15   7

        TreeNode root2 = new TreeNode(-10);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(20);
        root2.right.left = new TreeNode(15);
        root2.right.right = new TreeNode(7);

        // Test Case 3: All negative values
        //          -3
        //         /  \
        //       -2   -5

        TreeNode root3 = new TreeNode(-3);
        root3.left = new TreeNode(-2);
        root3.right = new TreeNode(-5);

        // Test Case 4: Single node
        TreeNode root4 = new TreeNode(5);

        // Test Case 5: Maximum path lies entirely in a subtree
        //          10
        //         /  \
        //        2   -10
        //       / \
        //      20  1

        TreeNode root5 = new TreeNode(10);
        root5.left = new TreeNode(2);
        root5.right = new TreeNode(-10);
        root5.left.left = new TreeNode(20);
        root5.left.right = new TreeNode(1);

        // Test Case 6: Path involving a negative intermediate node
        //          5
        //         / \
        //        4  -2
        //       / \
        //      11  3
        //     / \
        //    7   2

        TreeNode root6 = new TreeNode(5);
        root6.left = new TreeNode(4);
        root6.right = new TreeNode(-2);
        root6.left.left = new TreeNode(11);
        root6.left.right = new TreeNode(3);
        root6.left.left.left = new TreeNode(7);
        root6.left.left.right = new TreeNode(2);


        // Execute test cases

        System.out.println("========== Test Case 1 ==========");
        System.out.println("Expected: 6");
        System.out.println("Actual:   " + solution.maxPathSum(root1));

        System.out.println("\n========== Test Case 2 ==========");
        System.out.println("Expected: 42");
        System.out.println("Actual:   " + solution.maxPathSum(root2));

        System.out.println("\n========== Test Case 3 ==========");
        System.out.println("Expected: -2");
        System.out.println("Actual:   " + solution.maxPathSum(root3));

        System.out.println("\n========== Test Case 4 ==========");
        System.out.println("Expected: 5");
        System.out.println("Actual:   " + solution.maxPathSum(root4));

        System.out.println("\n========== Test Case 5 ==========");
        System.out.println("Expected: 33");
        System.out.println("Actual:   " + solution.maxPathSum(root5));

        System.out.println("\n========== Test Case 6 ==========");
        System.out.println("Expected: 27");
        System.out.println("Actual:   " + solution.maxPathSum(root6));
    }
}
