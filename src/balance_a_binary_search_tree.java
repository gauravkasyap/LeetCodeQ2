import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class balance_a_binary_search_tree {
    public static class TreeNode {
    int val;
    balance_a_binary_search_tree.TreeNode left;
    balance_a_binary_search_tree.TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, balance_a_binary_search_tree.TreeNode left, balance_a_binary_search_tree.TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

    public void inorder(TreeNode node, List<Integer> vals) {
        if (node == null) return;
        inorder(node.left, vals);
        vals.add(node.val);
        inorder(node.right, vals);
    }
    public TreeNode build(List<Integer> vals, int l, int r) {
        if (l > r) return null;
        int mid = (l + r) / 2;
        TreeNode node = new TreeNode(vals.get(mid));
        node.left  = build(vals, l, mid - 1);
        node.right = build(vals, mid + 1, r);
        return node;
    }
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> vals = new ArrayList<>();
        inorder(root, vals);
        return build(vals, 0, vals.size() - 1);
    }

    public static balance_a_binary_search_tree.TreeNode buildTree(Integer[] arr) {

        if (arr.length == 0 || arr[0] == null) return null;

        Queue<balance_a_binary_search_tree.TreeNode> queue = new LinkedList<>();
        balance_a_binary_search_tree.TreeNode root = new balance_a_binary_search_tree.TreeNode(arr[0]);
        queue.add(root);

        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            balance_a_binary_search_tree.TreeNode current = queue.poll();

            if (i < arr.length && arr[i] != null) {
                current.left = new balance_a_binary_search_tree.TreeNode(arr[i]);
                queue.add(current.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                current.right = new  balance_a_binary_search_tree.TreeNode(arr[i]);
                queue.add(current.right);
            }
            i++;
        }

        return root;
    }
    public static void main(String[] args) {
    balance_a_binary_search_tree balanceABinarySearchTree = new balance_a_binary_search_tree();
        Integer[] rootArray = {1,null,2,null,3,null,4,null,null};
        balance_a_binary_search_tree.TreeNode root = buildTree(rootArray);
        System.out.println(balanceABinarySearchTree.balanceBST(root));

    }
}
