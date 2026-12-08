import kotlin.math.abs
import kotlin.math.min

//  15A: Nearest Exit
//  https://codeforces.com/contest/2282/problem/A

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readIntegers() = readStrings().map { it.toInt() }

fun main() {
    repeat(readInt()) {
        val (n, a, b) = readIntegers()
        findNearestExit(n, a, b)
    }
}

private fun findNearestExit(n: Int, a: Int, b: Int) {
    (1..n).maxOfOrNull {
        min(abs(a - it), abs(b - it))
    }.also { println(it) }
}
