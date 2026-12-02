package UserInterface.Operation

import org.scalatest.funsuite.AnyFunSuiteLike
import Resource.Image

class CreateImageOperationTest extends AnyFunSuiteLike {

    test("execute operation") {

        var img = new Image(Array(Array()))
        val op = new CreateImageOperation(img)

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(img.width != 0)
        assert(img.height != 0)
    }

}
