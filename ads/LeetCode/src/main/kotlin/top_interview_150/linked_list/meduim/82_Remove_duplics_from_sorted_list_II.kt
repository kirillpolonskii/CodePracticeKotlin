package top_interview_150.linked_list.meduim

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}
class Solution82{
    fun deleteDuplicates(head: ListNode?): ListNode? {
        if (head == null || head.next == null) return head
        if (head.next!!.next == null){ // list.size == 2
            if (head.`val` == head.next!!.`val`){
                return null
            }
            else {
                return head
            }
        }
        // Проблема: prev и дубликат могут быты равны друг другу и добавление ещё одного указателя
        // эту проблему не решает
        var prevPotentDupl = head
        var potentDupl = head.next
        var newHead = prevPotentDupl
        // краевой случай: список начинается с цепи повторений
        while (potentDupl != null) {
            if (prevPotentDupl!!.`val` == potentDupl.`val`){ // сразу наткнулись на цепь одинаковых
                // найти конец цепи
                while(potentDupl!!.next != null && potentDupl.`val` == potentDupl.next!!.`val`){
                    potentDupl = potentDupl.next
                }
                if (prevPotentDupl == newHead){
                    prevPotentDupl = potentDupl.next
                    potentDupl = prevPotentDupl?.next
                    newHead = prevPotentDupl
                }
                else {
                    potentDupl = potentDupl.next
                }
            }
            else if (potentDupl.next != null && potentDupl.`val` == potentDupl.next!!.`val`){
                while(potentDupl!!.next != null && potentDupl.`val` == potentDupl.next!!.`val`){
                    potentDupl = potentDupl.next
                }
                prevPotentDupl.next = potentDupl.next
                potentDupl = potentDupl.next
            }
            else { // надо искать цепь повтроений и двигать оба
                prevPotentDupl = potentDupl
                potentDupl = potentDupl.next
            }
        }
        // краевой случай: список заканчивается цепью повторений
        return newHead
    }
}