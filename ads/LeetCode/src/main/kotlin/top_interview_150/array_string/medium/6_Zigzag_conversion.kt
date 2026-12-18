package top_interview_150.array_string.medium

class Solution6 {
    fun convert(s: String, numRows: Int): String {
        if (numRows == 1) return s
        val stringsInRows = mutableListOf<StringBuilder>()
        (1..numRows).forEach {
            stringsInRows.add(StringBuilder())
        }
        var i = 0
        if (numRows == 2) {
            var isFirstRow = true
            while (i < s.length) {
                stringsInRows[if (isFirstRow) 0 else 1].append(s[i])
                isFirstRow = !isFirstRow
                ++i
            }
            return stringsInRows.joinToString(separator = "")
        }
        val diagBlock = numRows - 2
        while (i < s.length) {
            for (j in 0..<numRows){
                stringsInRows[j].append(s[i])
                ++i
                if (i == s.length) break
            }
            if (i == s.length) break
            for (j in 1..diagBlock) {
                stringsInRows[numRows - 1 - j].append(s[i])
                ++i
                if (i == s.length) break
            }
        }
        return stringsInRows.joinToString(separator = "")

    }
}

fun main(){
    println(Solution6().convert("PAYPALISHIRING", 4))
}