package top_interview_150.binary_tree_bfs.medium

class TreeNode199(var `val`: Int) {
    val left: TreeNode199? = null
    val right: TreeNode199? = null
}

class Solution199 {
    fun rightSideView(root: TreeNode199?): List<Int> {
        val res = mutableListOf<Int>()
        if (root == null) return res
        val queue = mutableListOf(root)
        while (queue.isNotEmpty()) {
            val size = queue.size
            var rightmost = -1
            for (i in 0..<size){
                val curNode = queue.removeFirst()
                rightmost = curNode.`val`
                if (curNode.left != null) queue.add(curNode.left)
                if (curNode.right != null) queue.add(curNode.right)
            }
            res.add(rightmost)
        }
        return res
    }
}