/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null){
            return null;
        }
        TreeNode found = findPath(root, p.val, q.val);
        if(!exists(root, p.val) || !exists(root, q.val)){
            return null;
        }
        return (found!=null)?found : null;
    }
    private TreeNode findPath(TreeNode root, int B, int C){
        if(root==null || root.val==B || root.val==C){
            return root;
        }
        TreeNode left = findPath(root.left, B, C);
        TreeNode right = findPath(root.right, B, C);

        if(left!=null && right!=null){
            return root;
        }
        return (left!=null)? left:right;
    }
    private boolean exists(TreeNode root, int target){
        if(root==null){
            return false;
        }
        if(root.val==target){
            return true;
        }
        return exists(root.left, target) || exists(root.right, target);
    }
}