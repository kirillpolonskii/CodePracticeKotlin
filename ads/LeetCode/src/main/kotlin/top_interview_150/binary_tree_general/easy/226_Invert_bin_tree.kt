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
class TreeNode226(var `val`: Int) {
    var left: TreeNode226? = null
    var right: TreeNode226? = null
}
class Solution226 {
    fun invertTree(root: TreeNode226?): TreeNode226? {
        if (root != null){
            deepInvert(root)
        }
        return root
    }
    fun deepInvert(curParent: TreeNode226?){
        val tempNode = curParent?.right
        curParent?.right = curParent.left
        curParent?.left = tempNode
        if (curParent?.right != null){
            deepInvert(curParent.right)
        }
        if (curParent?.left != null){
            deepInvert(curParent.left)
        }
    }
}