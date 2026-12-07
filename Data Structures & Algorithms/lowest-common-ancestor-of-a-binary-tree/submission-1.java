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
        ArrayList<Integer> pathP = new ArrayList<>();
        ArrayList<Integer> pathQ = new ArrayList<>();

        boolean foundP = findPath(root, p.val, pathP);
        boolean foundQ = findPath(root, q.val, pathQ);

        int i=0;
        int lca = -1;
        while(i<pathP.size() && i<pathQ.size() && pathP.get(i).equals(pathQ.get(i))){
            lca = pathP.get(i);
            i++;
        }
        TreeNode LCA = new TreeNode(lca);
        return LCA;
    }
    private boolean findPath(TreeNode root, int target, ArrayList<Integer> path){
        if(root==null){
            return false;
        }
        path.add(root.val);
        if(root.val == target){
            return true;
        }
        if(findPath(root.left, target, path) || findPath(root.right, target, path)){
            return true;
        }
        path.remove(path.size()-1);
        return false;
    }
}