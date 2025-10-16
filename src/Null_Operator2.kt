fun main(args: Array<String>) {
    // Null safety
    // The !! operator
    var maybeNumber: Int? = 15
    println(maybeNumber!! * 2) // boleh, karena belum null

    maybeNumber = null
    // Gunakan safe call (?.) dan elvis operator (?:)
    println(maybeNumber?.times(2) ?: "Error: maybeNumber bernilai null")
}
