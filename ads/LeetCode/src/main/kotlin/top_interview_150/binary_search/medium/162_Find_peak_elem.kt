package top_interview_150.binary_search.medium

class Solution162 {
    fun findPeakElement(nums: IntArray): Int {
        if (nums.size == 1) return 0
        if (nums[0] > nums[1]) return 0
        if (nums[nums.lastIndex] > nums[nums.lastIndex - 1]) return nums.lastIndex
        println(nums.joinToString(" "))
        var left = 0
        var right = nums.size - 1
        var mid = (nums.size - 1) / 2
        while ((nums[mid] <= nums[mid - 1] || nums[mid] <= nums[mid + 1]) && right != left){
            println("$left  $mid  $right")
            if (nums[mid + 1] > nums[mid]){
                left = mid + 1
                mid = (right + left) / 2
            }
            else if (nums[mid - 1] > nums[mid]) {
                right = mid - 1
                mid = (right + left) / 2
            }
            println("m $left  $mid  $right")
            if (mid == 0){
                if (nums[mid] > nums[mid + 1]) break
                else {
                    ++mid
                }
            }
            if (mid == nums.size - 1){
                if (nums[mid] > nums[mid - 1]) break
                else {
                    --mid
                }
            }
            println("a $left  $mid  $right")
        }
        return mid
    }
}

fun main(){
    println(Solution162().findPeakElement(intArrayOf(3,4,3,2,1)))
}