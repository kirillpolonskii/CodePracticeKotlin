package top_interview_150.binary_search_tree.easy

/**
 * Example:
 * var ti = TreeNode530(5)
 * var v = ti.`val`
 * Definition for a binary tree node.
 * class TreeNode530(var `val`: Int) {
 *     var left: TreeNode530? = null
 *     var right: TreeNode530? = null
 * }
 */
class TreeNode530(var `val`: Int) {
    var left: TreeNode530? = null
    var right: TreeNode530? = null
}
class Solution {
    val treeAsList = mutableListOf<Int>()
    fun getMinimumDifference(root: TreeNode530?): Int {
        populateList(root)
        println(treeAsList.joinToString())
        var minDiff = Int.MAX_VALUE
        for (i in 0..treeAsList.size - 2){
            minDiff = kotlin.math.min(minDiff, kotlin.math.abs(treeAsList[i] - treeAsList[i + 1]))
        }
        return minDiff
    }

    fun populateList(root: TreeNode530?) {
        if (root != null){
            populateList(root.left)
            treeAsList.add(root.`val`)
            populateList(root.right)
        }
    }
}

fun main(){
    val root = TreeNode530(1)
    root.left = null
    root.right = TreeNode530(3)
    root.right!!.left = TreeNode530(2)
    println(Solution().getMinimumDifference(
        root
    ))
}