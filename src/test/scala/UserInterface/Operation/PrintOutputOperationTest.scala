package UserInterface.Operation

import org.scalatest.funsuite.AnyFunSuiteLike

class PrintOutputOperationTest extends AnyFunSuiteLike {

    val DATA_STRING: String = "012\n345\n678\n"

    test("execute operation") {

        val stream = new java.io.ByteArrayOutputStream()
        var ascii = new StringBuilder(DATA_STRING)
        val op = new PrintOutputOperation(ascii)

        Console.withOut(stream) {
            val tryOp = op.execute()
            assert(tryOp.isSuccess)
        }

        assert(stream.toString == (DATA_STRING + System.lineSeparator))
    }

}
