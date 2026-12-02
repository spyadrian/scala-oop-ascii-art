package UserInterface.Operation

import org.scalatest.funsuite.AnyFunSuiteLike
import Resource.Image

class BrightnessOperationTest extends AnyFunSuiteLike {

    val DATA_ARRAY: Array[Array[Int]] = Array(
        Array(0xFF000000),
        Array(0xFFBBBBBB),
    )

    test("execute operation with number as param") {

        var img = new Image(DATA_ARRAY)
        val op = new BrightnessOperation(img, "57")

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(img.data(0)(0) == 0xFF393939)
        assert(img.data(1)(0) == 0xFFF4F4F4)
    }

    test("execute operation with negative number param") {

        var img = new Image(DATA_ARRAY)
        val op = new BrightnessOperation(img, "-20")

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(img.data(0)(0) == 0xFF000000)
        assert(img.data(1)(0) == 0xFFA7A7A7)
    }

    test("execute operation with text as param") {

        var img = new Image(DATA_ARRAY)
        val op = new BrightnessOperation(img, "abc")

        val tryOp = op.execute()
        assert(tryOp.isFailure)
        assertThrows[NumberFormatException](tryOp.get)
    }

    test("execute operation with nothing as param") {

        var img = new Image(DATA_ARRAY)
        val op = new BrightnessOperation(img, "")

        val tryOp = op.execute()
        assert(tryOp.isFailure)
        assertThrows[NumberFormatException](tryOp.get)
    }

}
