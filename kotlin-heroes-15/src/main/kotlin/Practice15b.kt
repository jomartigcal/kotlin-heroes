//  15B: Diverse Strings
//  https://codeforces.com/contest/2286/problem/B

private fun readInt() = readln().toInt()

fun main() {
    repeat(readInt()) {
        checkStringDiversity(readln())
    }
}

private fun checkStringDiversity(string: String) {
    val list = string.toList()
    val newList = list.sorted().zipWithNext { a, b -> b - a }

    val diverse = string.length == list.distinct().size &&
            newList.all { it == 1 }
    println(if (diverse) "Yes" else "No")
}
