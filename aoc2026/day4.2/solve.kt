import net.panayotov.util.Lines

fun main() {
    val barcodeBuilder = StringBuilder()

    for (line in Lines) {
        barcodeBuilder.append(line)
    }

    val score = findShortest(barcodeBuilder.toString())

    println("Answer = $score")
}

fun findShortest(barcode: String): Int {
    for (subcodeLength in 1..<barcode.length) {
        if (checkPrefix(barcode, subcodeLength)) {
            // We're looking for the shortest so first one in wins.
            return subcodeLength
        }
    }

    return barcode.length
}

fun checkPrefix(barcode: String, length: Int): Boolean {
    var prefix = barcode.substring(0, length).toCharArray()

    var valid = true

    for (repetition in 1..barcode.length / length + 1) {
        for (i in 0..<length) {
            val iRepetition = length * repetition + i

            // The iteration doesn't have to divide evenly into the barcode. The printer will just
            // cut off when we reach the length.
            if (iRepetition >= barcode.length) {
                continue
            }

            if (prefix[i] == '?' && barcode[iRepetition] != '?') {
                // '?' isn't a wildcard, we have to actually pick one for it. In order for this
                // prefix to work we would have to be the first one that a '?' hits.
                prefix[i] = barcode[iRepetition]
            }

            if (!match(prefix[i], barcode[iRepetition])) {
                valid = false
                break
            }
        }

        if (!valid) {
            break
        }
    }

    return valid
}

fun match(a: Char, b: Char) = (a == b || a == '?' || b == '?')
