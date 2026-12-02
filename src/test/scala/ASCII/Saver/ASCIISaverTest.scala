package ASCII.Saver

import org.scalatest.funsuite.AnyFunSuiteLike

import java.io.{File, FileNotFoundException}
import scala.io.Source

class ASCIISaverTest extends AnyFunSuiteLike {

    val RESOURCE_PATH: String = "../../resources/"
    val FILENAME: String = "sampleAscii.txt"
    val DATA_STRING: String = "012\n345\n678\n"

    test("Printing in the console") {

        val stream = new java.io.ByteArrayOutputStream()
        val ascii = new StringBuilder(DATA_STRING)

        Console.withOut(stream) { ASCIISaver.printASCII(ascii) }
        assert(stream.toString == (DATA_STRING + System.lineSeparator))
    }

    test("Saving Ascii") {

        val ascii = new StringBuilder(DATA_STRING)
        val resourcePath = getClass.getResource(RESOURCE_PATH).getPath
        val targetFile = new File(resourcePath + "/" + FILENAME)

        assert(ASCIISaver.saveASCII(ascii, targetFile).isSuccess)
        assert(targetFile.exists)

        val bufSource = Source.fromFile(targetFile)
        val verifyString = bufSource.mkString
        bufSource.close()

        assert(verifyString == DATA_STRING)
    }

    test("Trying to save an Ascii giving a unexisting file") {

        val ascii = new StringBuilder(DATA_STRING)
        val resourcePath = getClass.getResource(RESOURCE_PATH).getPath
        val targetFile = new File(resourcePath + "/aaa/bbb/ccc/ddd" + FILENAME)

        assertThrows[FileNotFoundException](ASCIISaver.saveASCII(ascii, targetFile).get)
    }
}
