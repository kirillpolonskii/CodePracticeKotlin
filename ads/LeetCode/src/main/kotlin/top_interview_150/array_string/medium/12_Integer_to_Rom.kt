package top_interview_150.array_string.medium

class Solution12 {
    val valToNumer = mapOf(
        1 to "I",
        2 to "II",
        3 to "III",
        4 to "IV",
        5 to "V",
        6 to "VI",
        7 to "VII",
        8 to "VIII",
        9 to "IX",
        10 to "X",
        20 to "XX",
        30 to "XXX",
        40 to "XL",
        50 to "L",
        60 to "LX",
        70 to "LXX",
        80 to "LXXX",
        90 to "XC",
        100 to "C",
        200 to "CC",
        300 to "CCC",
        400 to "CD",
        500 to "D",
        600 to "DC",
        700 to "DCC",
        800 to "DCCC",
        900 to "CM",
        1000 to "M",
        2000 to "MM",
        3000 to "MMM"
    )
    fun intToRoman(num: Int): String {
        val decimalComps = intArrayOf(0, 0, 0, 0)
        var numCopy = num
        val ans = StringBuilder()
        var ind = 3
        while (numCopy > 0){
            decimalComps[ind] = numCopy % 10
            numCopy /= 10
            --ind
        }
        if (decimalComps[0] != 0){
            ans.append(valToNumer[decimalComps[0] * 1000])
        }
        if (decimalComps[1] != 0){
            ans.append(valToNumer[decimalComps[1] * 100])
        }
        if (decimalComps[2] != 0){
            ans.append(valToNumer[decimalComps[2] * 10])
        }
        if (decimalComps[3] != 0){
            ans.append(valToNumer[decimalComps[3]])
        }
        return ans.toString()
    }
}
fun main (){
    println(Solution12().intToRoman(1994))
}