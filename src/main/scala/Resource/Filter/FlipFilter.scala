package Resource.Filter

import Resource.Image
import scala.util.Try

/**
 * Represents a FlipFilter to flip an Image along a specified axis.
 *
 * @param axe The axis ('x' or 'y') along which the Image will be flipped.
 * @param src The source Image to be flipped.
 */
class FlipFilter(val axe: Char, src: Image) extends ImageDecorator(src) {

    private val AXE_X: Char = 'x'
    private val AXE_Y: Char = 'y'

    private def axeNotSupported(): UnsupportedOperationException = throw new UnsupportedOperationException("The axe provide is not supported.")

    private def swapArray(arr: Array[Array[Int]], x1: Int, x2: Int): Unit = {
        val tmp = arr(x1)
        arr(x1) = arr(x2)
        arr(x2) = tmp
    }

    override def data: Array[Array[Int]] = {

        var arr: Array[Array[Int]] = _wrappee.data

        axe.toLower match {
            case AXE_X =>
                // using the transpose, because looping across all the image was taking to much time
                arr = arr.transpose
                for (y <- 0 until height / 2)
                    swapArray(arr, y, (height - 1) - y)

                arr = arr.transpose

            case AXE_Y =>
                for (x <- 0 until width / 2)
                    swapArray(arr, x, (width - 1) - x)

            case _ => axeNotSupported()
        }

        arr
    }

    override def getPixel(x: Int, y: Int): Try[Int] = Try {

        val (a, r, g, b): (Int, Int, Int, Int) = getARGB(x, y).get
        ARGBToPixel(a, r, g, b)
    }

    override def getARGB(x: Int, y: Int): Try[(Int, Int, Int, Int)] = Try {

        axe.toLower match {
            case AXE_X => _wrappee.getARGB(x, (height - 1) - y).get
            case AXE_Y => _wrappee.getARGB((width - 1) - x, y).get
            case _ => throw axeNotSupported()
        }
    }

}
