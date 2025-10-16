fun main(args: Array<String>) {
    var maybeNumber: Int? = 15
    maybeNumber = null
    println(maybeNumber?.times(2) ?: "Nilai null tidak bisa dikalikan")

    var s1 = "Hello"
    var s2: String? = "World"
    println(s1.length)
    println(s2?.length ?: "String s2 bernilai null")
}
