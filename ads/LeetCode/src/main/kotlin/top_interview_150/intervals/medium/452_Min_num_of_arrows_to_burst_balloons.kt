package top_interview_150.intervals.medium

class Solution452 {
    fun findMinArrowShots(points: Array<IntArray>): Int {

        points.sortWith(Comparator { o1, o2 ->
            if (o1[1] < o2[1]) -1 else if (o1[1] > o2[1]) 1 else 0
        }) // maybe add sorting by start points if ends are equal
        var arrows = 1 // min points belonging to at least 1 interval
        var curPoint = points[0][1]
        for (i in 1..points.lastIndex) {
            if (points[i][0] > curPoint){
                ++arrows
                curPoint = points[i][1]
            }
        }
        return arrows
    }
}

fun main(){
    Solution452().findMinArrowShots(arrayOf(intArrayOf(14, 18), intArrayOf(1, 2),
        intArrayOf(18, 100),
        intArrayOf(8, 18),
        intArrayOf(3, 5)))
}