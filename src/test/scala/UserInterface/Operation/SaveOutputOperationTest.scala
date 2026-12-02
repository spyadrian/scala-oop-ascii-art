package UserInterface.Operation

import org.scalatest.funsuite.AnyFunSuiteLike
import java.io.File
import scala.io.Source

class SaveOutputOperationTest extends AnyFunSuiteLike {

    val RESOURCE_PATH: String = "../../resources/"
    val FILENAME: String = "sampleAscii.txt"
    val DATA_STRING: String = "012\n345\n678\n"

    test("execute operation") {

        val ascii = new StringBuilder(DATA_STRING)
        val resourcePath = getClass.getResource(RESOURCE_PATH).getPath
        val targetFile = resourcePath + "/" + FILENAME
        val op = new SaveOutputOperation(ascii, targetFile)

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(new File(targetFile).exists)

        val bufSource = Source.fromFile(targetFile)
        val verifyString = bufSource.mkString
        bufSource.close()

        assert(verifyString == DATA_STRING)
    }

}
