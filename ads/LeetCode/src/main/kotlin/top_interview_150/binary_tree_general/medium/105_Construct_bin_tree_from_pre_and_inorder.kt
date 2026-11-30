package top_interview_150.binary_tree_general.medium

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
class TreeNode105(var `val`: Int) {
    var left: TreeNode105? = null
    var right: TreeNode105? = null
}
class Solution {
    var _curPreorderPos: Int = 0
    fun buildTree(preorder: IntArray, inorder: IntArray): TreeNode105? {
        val root = TreeNode105(preorder[0])
        leftRightBuilder(root, inorder, preorder, _curPreorderPos)
        return root
    }
    fun leftRightBuilder(curRoot: TreeNode105, curInorder: IntArray, preorder: IntArray, curPreorderPos: Int){
        val curRootInoPos = curInorder.indexOf(curRoot.`val`)
        // заходить в рекурсию только после установки ссылок
        if (curRootInoPos > 0){ // если левое поддерево непустое
            ++_curPreorderPos
            val leftTreeRoot = TreeNode105(preorder[_curPreorderPos])
            curRoot.left = leftTreeRoot
            if (curInorder.size > 2){
                leftRightBuilder(leftTreeRoot,
                    curInorder.sliceArray(0..<curRootInoPos), preorder, _curPreorderPos)
            }

        }
        if (curRootInoPos < curInorder.size - 1){ // если правое поддерево непустое
            ++_curPreorderPos
            val rightTreeRoot = TreeNode105(preorder[_curPreorderPos])
            curRoot.right = rightTreeRoot
            if (curInorder.size > 2){
                leftRightBuilder(rightTreeRoot,
                    curInorder.sliceArray(curRootInoPos + 1..<curInorder.size),
                    preorder, _curPreorderPos)
            }
        }

    }
}