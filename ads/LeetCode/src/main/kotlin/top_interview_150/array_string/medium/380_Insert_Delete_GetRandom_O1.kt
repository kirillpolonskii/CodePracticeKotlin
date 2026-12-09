package top_interview_150.array_string.medium

class RandomizedSet380() {
    val hashTable = hashSetOf<Int>()
    fun insert(`val`: Int): Boolean {
        return hashTable.add(`val`)
    }

    fun remove(`val`: Int): Boolean {
        return hashTable.remove(`val`)
    }

    fun getRandom(): Int {
        return hashTable.random()
    }

}