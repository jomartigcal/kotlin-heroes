//  15A: Minutes Before the New Year
//  https://codeforces.com/contest/2286/problem/A

private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readIntegers() = readStrings().map { it.toInt() }

fun main() {
    repeat(readInt()) {
        val time = readIntegers()
        computeMinutes(time)
    }
}

private fun computeMinutes(hourMinutes: List<Int>) {
    val hour = hourMinutes.first()
    val minute = hourMinutes.last()

    val minutes = (23 - hour) * 60 + (60 - minute)

    println(minutes)
}
