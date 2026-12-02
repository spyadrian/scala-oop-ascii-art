package ASCII.Saver

import java.io._
import scala.util.Try

/**
 * Object responsible for saving ASCII-related data or tables.
 * Provides methods to save or print ASCII-related information.
 */
object ASCIISaver {

    def printASCII(ascii: StringBuilder): Unit = {

        println(ascii)
    }

    def saveASCII(ascii: StringBuilder, file: File): Try[Unit] = Try {

        val writer = new PrintWriter(file)
        writer.print(ascii.toString())
        writer.close()
    }

}
