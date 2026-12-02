package Resource.Filter

import Resource.Image
import scala.util.Try

/**
 * Represents a GreyscaleFilter to convert an Image to greyscale.
 *
 * @param src The source Image to be converted to greyscale.
 */
class GreyscaleFilter(src: Image) extends ImageDecorator(src) {

    private def computeGreyscale(r: Int, g: Int, b: Int): Int = ((0.3 * r) + (0.59 * g) + (0.11 * b)).toInt

    override def data: Array[Array[Int]] = {

        var arr: Array[Array[Int]] = _wrappee.data

        for (x <- 0 until width) {
            for (y <- 0 until height) {

                val (a, r, g, b) = pixelToARGB(arr(x)(y))
                val greyscale = computeGreyscale(r, g, b)
                arr(x)(y) = ARGBToPixel(a, greyscale, greyscale, greyscale)
            }
        }

        arr
    }

    override def getPixel(x: Int, y: Int): Try[Int] = Try {

        val (a, r, g, b): (Int, Int, Int, Int) = getARGB(x, y).get
        ARGBToPixel(a, r, g, b)
    }

    override def getARGB(x: Int, y: Int): Try[(Int, Int, Int, Int)] = Try {

        val (a, r, g, b): (Int, Int, Int, Int) = _wrappee.getARGB(x, y).get
        val grey = computeGreyscale(r, g, b)
        (a, grey, grey, grey)
    }

}