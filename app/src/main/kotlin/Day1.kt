import reader.Reader

class Day1 {
  private val max = 100
  private val reader = Reader()

  fun part1(path: String): Int {
    val lines = reader.readLines(path)

    var current = 50
    var zeros = 0
    for (line in lines) {
      // handle index movement
      val direction = line.take(1)
      var value = line.drop(1).toInt()
      if (direction == "L") {
        value = max - (value % max)
      }
      current = (current + value) % max

      // count zeros
      if (current == 0) {
        zeros++
      }
    }
    return zeros
  }

  fun part2(path: String): Int {
    val lines = reader.readLines(path)

    var current = 50
    var zerosCrossed = 0
    for (line in lines) {
      val direction = line.take(1)
      var value = line.drop(1).toInt()

      // count zero cross
      if (direction == "L") {
        val reverseCurrent = if (current == 0) 0 else max - current
        zerosCrossed += (reverseCurrent + value) / max
      } else {
        zerosCrossed += (current + value) / max
      }

      // handle index movement
      if (direction == "L") {
        value = max - (value % max)
      }
      current = (current + value) % max
    }
    return zerosCrossed
  }

  fun printSolutions() {
    val sampleP1 = part1("day01/sample.txt")
    val sampleP2 = part2("day01/sample.txt")
    val part1 = part1("day01/input.txt")
    val part2 = part2("day01/input.txt")
    println("sample p1: $sampleP1")
    println("sample p2: $sampleP2")
    println("part1: $part1")
    println("part2: $part2")
  }
}
