package UserInterface.Operation

import org.scalatest.funsuite.AnyFunSuiteLike
import Resource.Image

class InvertOperationTest extends AnyFunSuiteLike {


    val DATA_ARRAY: Array[Array[Int]] = Array(
        Array(0xFF000000),
        Array(0xFFBBBBBB),
    )

    test("execute operation") {

        var img = new Image(DATA_ARRAY)
        val op = new InvertOperation(img)

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(img.data(0)(0) == 0xFFFFFFFF)
        assert(img.data(1)(0) == 0xFF444444)
    }
}
