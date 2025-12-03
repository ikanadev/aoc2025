package reader

import java.io.File
import java.io.BufferedReader
import java.io.InputStream

class Reader {
  fun readFile(path: String): String {
    val url = object {}.javaClass.classLoader.getResource(path) ?: throw Exception("Could not find $path")
    return url.readText()
  }

  fun readLines(path: String): List<String> {
    val url = object {}.javaClass.classLoader.getResource(path) ?: throw Exception("Could not find $path")
    return url.openStream().bufferedReader().use { it.readLines() }
  }

  fun getBufferedReader(path: String): BufferedReader {
    val url = object {}.javaClass.classLoader.getResource(path) ?: throw Exception("Could not find $path")
    return url.openStream().bufferedReader()
  }

  fun getInputStream(path: String): InputStream {
    val url = object {}.javaClass.classLoader.getResource(path) ?: throw Exception("Could not find $path")
    return url.openStream()
  }
}
