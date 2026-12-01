package top_interview_150.binary_search_tree.medium

class TreeNode230(var `val`: Int) {
    val left: TreeNode230? = null
    val right: TreeNode230? = null
}

class Solution230 {
    var curK = 1
    var smallestKth = 0
    fun kthSmallest(root: TreeNode230?, k: Int): Int {
        dfsStopOnK(root!!, k)
        return smallestKth
    }
    fun dfsStopOnK(curNode: TreeNode230, k: Int){
        if (curNode.left != null){
            dfsStopOnK(curNode.left, k)
        }

        if (curK == k){
            smallestKth = curNode.`val`
            curK = 100_000
            return
        }
        else {
            ++curK
            if (curNode.right != null){
                dfsStopOnK(curNode.right, k)
            }
        }
    }
}