import java.util.LinkedList;
import java.util.Queue;

public class balanced_binary_tree {
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public boolean isBalanced(TreeNode root) {
            return height(root)!=-1;
    }
    public int height(TreeNode node){
        if (node==null) return 0;

        int left= height(node.left);
        if (left==-1) return -1;

        int right=height(node.right);
        if (right==-1) return -1;

        if (Math.abs(left-right)>1) return -1;

        return 1+Math.max(left,right);
    }
    public static TreeNode buildTree(Integer[] arr) {

        if (arr.length == 0 || arr[0] == null) return null;

        Queue<TreeNode> queue = new LinkedList<>();
        TreeNode root = new TreeNode(arr[0]);
        queue.add(root);

        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode current = queue.poll();

            if (i < arr.length && arr[i] != null) {
                current.left = new TreeNode(arr[i]);
                queue.add(current.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                current.right = new TreeNode(arr[i]);
                queue.add(current.right);
            }
            i++;
        }

        return root;
    }
    public static void main(String[] args) {
        balanced_binary_tree balancedBinaryTree =new balanced_binary_tree();
        Integer[] rootArray = {};
        TreeNode root = buildTree(rootArray);
        System.out.println(balancedBinaryTree.isBalanced(root));
    }
}
