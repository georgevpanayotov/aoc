import java.util.Scanner
import net.panayotov.util.Direction
import net.panayotov.util.GraphLike
import net.panayotov.util.Grid
import net.panayotov.util.Lines
import net.panayotov.util.Point
import net.panayotov.util.Scanners
import net.panayotov.util.edsger
import net.panayotov.util.findMinMax

const val PATTERN = "roygbv"

fun compute(line: String) {
    var score = 0
    var position = 0

    for (instruction in line) {
        val i = PATTERN.indexOf(instruction)
        if (i < 0) {
            error("NOT FOUND")
        }

        score += if (i > position) {
            i - position
        } else {
            i + PATTERN.length - position
        }

        position = i
    }

    println("Answer = $score")
}

fun main() {
    var program = ""

    for (line in Lines) {
        compute(line)
    }
}
