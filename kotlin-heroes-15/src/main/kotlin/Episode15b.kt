//  15B: Subscription Extensions
//  https://codeforces.com/contest/2282/problem/B

private fun readInt() = readln().toInt()

fun main() {
    val logs = mutableListOf<String>()
    repeat(readInt()) {
        logs.add(readln())
    }
    checkLogs(logs)
}

private fun checkLogs(logs: List<String>) {
    val map = mutableMapOf<String, Long>()

    logs.forEach { log ->
        val time = log.substringBefore(" ").toInt()
        val action = log.substringAfter("$time ").substringBefore(" ")
        val user = log.substringAfter("$action ").substringBefore(" ")
        val d = log.substringAfter("$user ", "")

        if (action == "BUY") {
            val count = map.getOrDefault(user, 0)
            map[user] = time + d.toLong()
            if (count > time) {
                map[user] = count + d.toLong()
            } else {
                map[user] = time + d.toLong()
            }
        } else if (action == "CHECK") {
            val count = map.getOrDefault(user, 0)
            if (count > time && count > 0) println("YES") else println("NO")
        }
    }
}
