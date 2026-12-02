package UserInterface.Operation

import org.scalatest.funsuite.AnyFunSuiteLike
import Resource.Image

class ASCIIConvertionOperationTest extends AnyFunSuiteLike {

    val DATA_STRING: String = "0123456789"

    val DATA_ARRAY: Array[Array[Int]] = Array(
        Array(0xFF000000, 0xFF444444, 0xFF888888),
        Array(0xFFBBBBBB, 0xFFDDDDDD, 0xFFFFFFFF),
    )

    test("execute operation with \"Bourkes\" and \"\" params") {

        var img = new Image(DATA_ARRAY)
        var ascii = new StringBuilder
        val op = new ASCIIConvertionOperation(img, ascii, "bourkes", "params")

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(ascii.toString == "$-\nwI\nj \n")
    }

    test("execute operation with \"custom\" and \"" + DATA_STRING + "\" params") {

        var img = new Image(DATA_ARRAY)
        var ascii = new StringBuilder
        val op = new ASCIIConvertionOperation(img, ascii, "custom", DATA_STRING)

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(ascii.toString == "07\n28\n59\n")
    }

}
