package algoapi.lib;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BinarySearchTree {
    private TreeNode root;

    public TreeNode getRoot() { return root; }

    public void insert(int value) {
        root = insertRec(root, value);
    }

    private TreeNode insertRec(TreeNode curr, int value) {
        if (curr == null) return new TreeNode(value);
        if (value < curr.getValue()) curr.setLeft(insertRec(curr.getLeft(), value));
        else if (value > curr.getValue()) curr.setRight(insertRec(curr.getRight(), value));
        return curr;
    }

    public boolean search(int value) {
        TreeNode curr = root;
        while (curr != null) {
            if (value == curr.getValue()) return true;
            curr = value < curr.getValue() ? curr.getLeft() : curr.getRight();
        }
        return false;
    }

    public List<Integer> preorder() {
        List<Integer> out = new ArrayList<>();
        preorderRec(root, out);
        return out;
    }

    private void preorderRec(TreeNode node, List<Integer> out) {
        if (node == null) return;
        out.add(node.getValue());
        preorderRec(node.getLeft(), out);
        preorderRec(node.getRight(), out);
    }

    public List<Integer> inorder() {
        List<Integer> out = new ArrayList<>();
        inorderRec(root, out);
        return out;
    }

    private void inorderRec(TreeNode node, List<Integer> out) {
        if (node == null) return;
        inorderRec(node.getLeft(), out);
        out.add(node.getValue());
        inorderRec(node.getRight(), out);
    }

    public List<Integer> postorder() {
        List<Integer> out = new ArrayList<>();
        postorderRec(root, out);
        return out;
    }

    private void postorderRec(TreeNode node, List<Integer> out) {
        if (node == null) return;
        postorderRec(node.getLeft(), out);
        postorderRec(node.getRight(), out);
        out.add(node.getValue());
    }

    public List<Integer> levelOrder() {
        List<Integer> out = new ArrayList<>();
        if (root == null) return out;
        LinkedList<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            out.add(curr.getValue());
            if (curr.getLeft() != null) q.add(curr.getLeft());
            if (curr.getRight() != null) q.add(curr.getRight());
        }
        return out;
    }
}