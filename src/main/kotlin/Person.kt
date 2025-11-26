data class Person(
    private val name: String,
    private val age: Int
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Person) return false
        return this.name == other.name && this.age == other.age
    }

    override fun hashCode(): Int {
        return name.hashCode()
    }
}

fun main() {
    val person1 = Person("Jack", 25)
    val person2 = Person("Jack", 27)
    val person3 = Person("Bob", 26)

    val hashMap = HashMap<Person, String>()

    hashMap[person1] = "Programmer"
    hashMap[person2] = "Driver"
    hashMap[person3] = "Diver"

    val programmer = hashMap[person1]
    val driver = hashMap[person2]
    val diver = hashMap[person3]

    println(person1 == person2)
    println(person1 == person3)

    println(programmer)
    println(driver)
    println(diver)

    println(hashMap)
}
