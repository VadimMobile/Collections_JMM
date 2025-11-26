data class Node(
    val value: Int,
    var next: Node? = null
)

class LinkedList {

    private var head: Node? = null

    fun add(value: Int) {
        val newElement = Node(value)
        if (head == null) {
            head = newElement
        } else {
            var current = head
            while (current?.next != null) {
                current = current.next
            }
            current?.next = newElement
        }
    }

    fun remove(value: Int): Boolean {
        var current = head
        var prev: Node? = null

        while (current != null) {
            if (current.value == value) {
                if (prev == null) {
                    head = current.next
                } else {
                    prev.next = current.next
                }
                return true
            }
            prev = current
            current = current.next
        }
        return false
    }

    fun contains(value: Int): Boolean {
        var current = head
        while (current != null) {
            if (current.value == value) return true
            current = current.next
        }
        return false
    }

    fun printList() {
        var current = head
        while (current != null) {
            print("${current.value} -> ")
            current = current.next
        }
        println("null")
    }
}

fun main() {

    val linkedList = LinkedList()
    linkedList.add(1)
    linkedList.add(2)
    linkedList.add(3)

   linkedList.remove(2)

   println(linkedList.contains(1))

    println(linkedList.contains(2))

    linkedList.printList()
}