fun main() {
    var charA: Char = 'A'

    println(charA.isUpperCase())
    println(charA.isLowerCase())
    println(charA.isDigit())

    // Versi baru (pengganti toLowerCase())
    println(charA.lowercaseChar())

    val strA: String = charA.toString()
    println("Kini charA sudah menjadi String = $strA")
}