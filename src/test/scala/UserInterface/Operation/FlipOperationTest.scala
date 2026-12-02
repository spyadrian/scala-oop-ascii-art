package UserInterface.Operation

import org.scalatest.funsuite.AnyFunSuiteLike
import Resource.Image

class FlipOperationTest extends AnyFunSuiteLike {

    val DATA_ARRAY: Array[Array[Int]] = Array(
        Array(0xFF000000, 0xFF444444, 0xFF888888),
        Array(0xFFBBBBBB, 0xFFDDDDDD, 0xFFFFFFFF),
    )

    test("execute operation with x as param") {

        var img = new Image(DATA_ARRAY)
        val op = new FlipOperation(img, "x")

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(img.data(0)(0) == 0xFF888888)
        assert(img.data(1)(0) == 0xFFFFFFFF)
        assert(img.data(1)(1) == 0xFFDDDDDD)
    }

    test("execute operation with y as param") {

        var img = new Image(DATA_ARRAY)
        val op = new FlipOperation(img, "y")

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(img.data(0)(0) == 0xFFBBBBBB)
        assert(img.data(1)(0) == 0xFF000000)
        assert(img.data(1)(1) == 0xFF444444)
    }

    test("execute operation with wrong param") {

        var img = new Image(DATA_ARRAY)
        val op = new FlipOperation(img, "asdasdsad")

        val tryOp = op.execute()
        assert(tryOp.isFailure)
        assertThrows[IllegalArgumentException](tryOp.get)
    }
}
