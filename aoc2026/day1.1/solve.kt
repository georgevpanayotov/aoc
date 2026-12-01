import java.util.Scanner
import net.panayotov.util.Direction
import net.panayotov.util.GraphLike
import net.panayotov.util.Grid
import net.panayotov.util.Lines
import net.panayotov.util.Point
import net.panayotov.util.Scanners
import net.panayotov.util.edsger
import net.panayotov.util.findMinMax

fun main() {
    val ids = mutableMapOf<Int, Int>()
    for (line in Lines) {
        val id = line.toInt()
        val count = ids.getOrDefault(id, 0)
        ids[id] = count + 1
    }

    val sorted = ids.entries.sortedBy {
        it.value
    }

    val len = sorted.size

    val score = sorted[len - 1].key * sorted[len - 2].key * sorted[len - 3].key

    println("Answer = $score")
}
