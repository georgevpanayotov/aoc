import net.panayotov.util.Grid
import net.panayotov.util.Point
import net.panayotov.util.times

fun main() {
    val grid = Grid.read('.')

    val trees = grid.findTrees()
    val score = countSquares(grid, trees)

    println("Answer = $score")
}

fun Grid<Char>.findTrees(): List<Point> {
    var points = mutableListOf<Point>()

    forPoints { pt, it ->
        if (it == '#') {
            points.add(pt)
        }
    }

    return points.toList()
}

fun countSquares(grid: Grid<Char>, trees: List<Point>): Int {
    val squares = mutableSetOf<Square>()

    for (treeA in trees) {
        for (treeB in trees) {
            grid.checkSquare(treeA, treeB)?.let { squares.add(it) }
        }
    }

    return squares.size
}

data class Square(val points: Set<Point>) {
    init {
        if (points.size != 4) {
            error("Invalid square $points")
        }
    }
}

fun Grid<Char>.checkSquare(treeA: Point, treeB: Point): Square? {
    if (treeA == treeB) {
        return null
    }

    // NOTE: We can assume that A and B are trees because we pre-computed that.
    val points = mutableSetOf(treeA, treeB)
    var vector = treeB - treeA

    vector = vector.rotateRight()
    val pointC = treeB + vector

    if (!isValid(pointC) || this[pointC] != '#') {
        return null
    }
    points.add(pointC)

    vector = vector.rotateRight()
    val pointD = pointC + vector

    if (!isValid(pointD) || this[pointD] != '#') {
        return null
    }
    points.add(pointD)

    return Square(points.toSet())
}
