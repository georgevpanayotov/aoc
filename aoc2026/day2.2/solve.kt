import net.panayotov.util.Lines

const val PATTERN = "roygbv"

fun compute(line: String) {
    var score = 0
    var position = 0

    for (instruction in line) {
        val i = PATTERN.indexOf(instruction)
        if (i < 0) {
            error("NOT FOUND")
        }

        score +=
            if (i > position) {
                i - position
            } else {
                i + PATTERN.length - position
            }

        position = i
    }

    println("Answer = $score")
}

fun optimizePattern(line: String) =
    line
        .toList()
        .sortedBy {
            val i = PATTERN.indexOf(it)
            if (i == 0) {
                PATTERN.length
            } else {
                i
            }
        }
        .reversed()
        .joinToString("")

fun main() {
    var program = ""

    for (line in Lines) {
        compute(optimizePattern(line))
    }
}
