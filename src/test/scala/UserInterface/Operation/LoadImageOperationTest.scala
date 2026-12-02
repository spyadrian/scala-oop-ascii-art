package UserInterface.Operation

import org.scalatest.funsuite.AnyFunSuiteLike
import Resource.Image

class LoadImageOperationTest extends AnyFunSuiteLike {

    val RESOURCE_PATH = "../../resources/"
    val FILENAME = "sampleJPG_100x100.jpg"

    test("execute operation") {

        var img = new Image(Array(Array()))
        val resourcePath = getClass.getResource(RESOURCE_PATH + FILENAME).getPath
        val op = new LoadImageOperation(img, resourcePath)

        val tryOp = op.execute()
        assert(tryOp.isSuccess)

        assert(img.width == 100)
        assert(img.height == 100)
        assert(img.data(0)(0) == 0xFFABADC2)
    }

}
