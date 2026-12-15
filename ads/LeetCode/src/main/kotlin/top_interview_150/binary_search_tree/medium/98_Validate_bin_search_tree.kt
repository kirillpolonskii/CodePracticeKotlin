package top_interview_150.binary_search_tree.medium

class TreeNode98(var `val`: Int) {
    val left: TreeNode98? = null
    val right: TreeNode98? = null
}
class Solution98 {
    val LRRList = mutableListOf<Int>()
    fun isValidBST(root: TreeNode98?): Boolean {
        if (root!!.left == null && root.right == null) return true
        buildLRR(root)
        for (i in 1..<LRRList.size){
            if (LRRList[i] <= LRRList[i - 1]){
                return false
            }
        }
        return true
    }

    fun buildLRR(curNode: TreeNode98){
        if (curNode.left != null){
            buildLRR(curNode.left)
        }
        LRRList.add(curNode.`val`)
        if (curNode.right != null){
            buildLRR(curNode.right)
        }
    }
}