package Resource.Filter

import Resource.Image
import scala.util.Try

/**
 * Represents a BrightnessFilter to adjust the brightness of an Image.
 *
 * @param brightness The brightness level to apply.
 * @param src        The source Image to be filtered.
 */
class BrightnessFilter(val brightness: Int, src: Image) extends ImageDecorator(new GreyscaleFilter(src)) {

    private def computeBrightness(greyscale: Int): Int = {

        var bright = greyscale + brightness

        if (bright > 255) bright = 255
        if (bright < 0) bright = 0

        bright
    }

    override def data: Array[Array[Int]] = {

        var arr: Array[Array[Int]] = _wrappee.data

        for (x <- 0 until width) {
            for (y <- 0 until height) {

                val (a, r, g, b) = pixelToARGB(arr(x)(y))
                val bright = computeBrightness(r) // from GreyFilter so (r == g == b)
                arr(x)(y) = ARGBToPixel(a, bright, bright, bright)
            }
        }

        arr
    }

    override def getPixel(x: Int, y: Int): Try[Int] = Try {

        val (a, r, g, b): (Int, Int, Int, Int) = getARGB(x, y).get
        ARGBToPixel(a, r, g, b)
    }

    override def getARGB(x: Int, y: Int): Try[(Int, Int, Int, Int)] = Try {

        // from GreyFilter so grey == r == g == b
        val (a, grey, _, _): (Int, Int, Int, Int) = _wrappee.getARGB(x, y).get
        val bright = computeBrightness(grey)
        (a, bright, bright, bright)
    }

}