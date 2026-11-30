package top_interview_150.binary_tree_general.easy

/**
 * Example:
 * var ti = TreeNode(5)
 * var v = ti.`val`
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */
class TreeNode112(var `val`: Int) {
    val left: TreeNode112? = null
    val right: TreeNode112? = null
}
class Solution112 {
    fun hasPathSum(root: TreeNode112?, targetSum: Int): Boolean {
        if (root == null){
            return false
        }
        else{
            return targetSumSearch(root, 0, targetSum)
        }
    }
    fun targetSumSearch(curNode: TreeNode112, curSum: Int, targetSum: Int): Boolean {
        if (curNode.left == null && curNode.right == null){ // is leaf
            if (curSum + curNode.`val` == targetSum){
                return true
            }
            else return false
        }
        else {
            if (curNode.left != null && curNode.right != null){
                return targetSumSearch(curNode.left, curSum + curNode.`val`, targetSum) ||
                        targetSumSearch(curNode.right, curSum + curNode.`val`, targetSum)
            }
            else if (curNode.left != null){
                return targetSumSearch(curNode.left, curSum + curNode.`val`, targetSum)
            }
            else {
                return targetSumSearch(curNode.right!!, curSum + curNode.`val`, targetSum)
            }
        }
    }
}