import java.util.Scanner
import net.panayotov.util.Direction
import net.panayotov.util.GraphLike
import net.panayotov.util.Grid
import net.panayotov.util.Lines
import net.panayotov.util.Point
import net.panayotov.util.Scanners
import net.panayotov.util.edsger
import net.panayotov.util.times
import net.panayotov.util.findMinMax

fun main() {
    var score = 0
    val grid = Grid.read('.')

    grid.forPoints { pt, it ->
        if (it == '#') {
            for (x in 1L..<grid.width - pt.x) {
                if (grid.checkSquare(pt, x)) {
                    score++
                }
            }
        }
    }

    println("Answer = $score")
}

fun Grid<Char>.checkSquare(point: Point, offset: Long) :Boolean{
    val east = point + offset * Direction.EAST.vector
    val south = point + offset * Direction.SOUTH.vector
    val southeast = point + offset * Direction.EAST.vector + offset * Direction.SOUTH.vector

    val points = listOf(point, east, south, southeast)

    for (testPoint in points) {
        if (!isValid(testPoint)) {
            return false
        }

        if (this[testPoint] != '#') {
            return false
        }
    }

    return true
}
