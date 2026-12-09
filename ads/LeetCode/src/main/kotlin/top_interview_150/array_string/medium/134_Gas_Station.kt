package top_interview_150.array_string.medium

class Solution134 {
    fun canCompleteCircuit(gas: IntArray, cost: IntArray): Int {
        var totalGain = 0
        var currGas = 0
        var startPoint = 0
        for (i in gas.indices) {
            totalGain += gas[i] - cost[i]
            currGas += gas[i] - cost[i]
            if (currGas < 0) {
                currGas = 0
                startPoint = i + 1
            }
        }
        return if (totalGain >= 0) startPoint else -1
    }


}

fun main (){
    println(Solution134().canCompleteCircuit(intArrayOf(5,1,2,3,4), intArrayOf(4,4,1,5,1)))
}