package top_interview_150.binary_tree_general.medium

import java.util.Deque
import java.util.LinkedList

class Node117(var `val`: Int) {
    var left: Node117? = null
    var right: Node117? = null
    var next: Node117? = null
}

class Solution117 {
    fun connect(root: Node117?): Node117? {
        if (root == null) return root
        val queue = ArrayDeque<Node117>()
        var curNode = root
        var curLevelSize = 1
        queue.add(curNode)
        while(queue.isNotEmpty()) {
            curLevelSize = queue.size
            for (i in 0..<curLevelSize) {
                curNode = queue.removeFirst()
                if (queue.isNotEmpty() && i != curLevelSize - 1) curNode.next = queue.first()
                if (curNode.left != null){
                    queue.add(curNode.left!!)
                }
                if (curNode.right != null){
                    queue.add(curNode.right!!)
                }
            }
        }
        return root
    }
}