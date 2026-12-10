package top_interview_150.hashmap.easy

class Solution205 {
    fun isIsomorphic(s: String, t: String): Boolean {
        val mapping = hashMapOf<Char, Char>()
        var isPossible = true
        for (i in 0..<s.length){
            if (!mapping.containsKey(s[i]) && !mapping.containsValue(t[i])){
                mapping[s[i]] = t[i]
            }
            else {
                if (mapping[s[i]] != t[i]){
                    isPossible = false
                }
            }
        }
        return isPossible
    }
}