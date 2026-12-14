package top_interview_150.two_pointers.easy

class Solution392 {
    fun isSubsequence(s: String, t: String): Boolean {
        if (s == "") return true
        if (t == "") return false
        var curSInd = 0
        var curTInd = 0
        var ans = true
        while (curTInd < t.length){
            if (s[curSInd] == t[curTInd]){
                ++curSInd
                ++curTInd
                if (curSInd == s.length){
                    break
                }
                if (curTInd == t.length){
                    ans = false
                }
            }
            else {
                ++curTInd
                if (curTInd == t.length){
                    ans = false
                }
            }
        }
        /*if (ans){

        }
        if (curSInd == s.length) return true*/
        return ans
    }
}