package top_interview_150.binary_tree_general.medium
class TreeNode101(var `val`: Int) {
    val left: TreeNode101? = null
    val right: TreeNode101? = null
}

class Solution101 {
    val NULL = 1000
    val RoLRList = mutableListOf<Int>()
    val RoRLList = mutableListOf<Int>()
    fun isSymmetric(root: TreeNode101?): Boolean {
        if (root == null || (root.left == null && root.right == null)) return true
        if ((root.left == null && root.right != null) ||
            (root.left != null && root.right == null)) return false
        buildRoLR(root.left!!)
        buildRoRL(root.right!!)
        if (RoLRList == RoRLList){
            return true
        }
        else return false
    }

    fun buildRoLR(curNode: TreeNode101) {
        RoLRList.add(curNode.`val`)
        if (curNode.left != null){
            buildRoLR(curNode.left)
            if (curNode.right != null){
                buildRoLR(curNode.right)
            }
            else{
                RoLRList.add(NULL)
            }
        }
        else{
            if (curNode.right != null){
                RoLRList.add(NULL)
                buildRoLR(curNode.right)
            }
        }
    }
    fun buildRoRL(curNode: TreeNode101) {
        RoRLList.add(curNode.`val`)
        if (curNode.right != null){
            buildRoRL(curNode.right)
            if (curNode.left != null){
                buildRoRL(curNode.left)
            }
            else{
                RoRLList.add(NULL)
            }
        }
        else{
            if (curNode.left != null){
                RoRLList.add(NULL)
                buildRoRL(curNode.left)
            }
        }
    }
}