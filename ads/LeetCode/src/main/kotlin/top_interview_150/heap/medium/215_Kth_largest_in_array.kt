package top_interview_150.heap.medium

import java.util.PriorityQueue

class Solution215 {
    fun findKthLargest(nums: IntArray, k: Int): Int {
        val heap = PriorityQueue<Int>(compareByDescending { it })
        nums.forEach {
            heap.add(it)
        }
        var ans = 0
        for (i in 0..<k){
            ans = heap.poll()
        }
        return ans
    }
}