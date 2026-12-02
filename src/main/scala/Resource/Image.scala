package Resource

import scala.util.Try

/**
 * Represents an Image with an array of arrays containing pixel intensity values.
 *
 * @param arr The array of arrays containing pixel intensity values for the Image.
 */
class Image(arr: Array[Array[Int]]) extends Resource {
    private var _data: Array[Array[Int]] = arr

    def data: Array[Array[Int]] = _data.map(_.clone)

    def data_=(arr: Array[Array[Int]]): Unit = _data = arr

    def height: Int = _data(0).length

    def width: Int = _data.length

    private def isPixelInRange(x: Int, y: Int): Try[Unit] = Try {

        if (x < 0 || x >= width || y < 0 || y >= height)
            throw new IndexOutOfBoundsException(s"The coordinates ($x, $y) are out of bounds: Width = $width, Height = $height")
    }

    protected def pixelToARGB(p: Int): (Int, Int, Int, Int) = ((p >> 24) & 0xff, (p >> 16) & 0xff, (p >> 8) & 0xff, p & 0xff)

    protected def ARGBToPixel(a: Int, r: Int, g: Int, b: Int): Int = (a << 24) + (r << 16) + (g << 8) + b

    def getPixel(x: Int, y: Int): Try[Int] = Try {

        isPixelInRange(x, y).get
        _data(x)(y)
    }

    def getARGB(x: Int, y: Int): Try[(Int, Int, Int, Int)] = Try {

        val p: Int = getPixel(x, y).get
        pixelToARGB(p)
    }

    def setPixel(x: Int, y: Int, p: Int): Try[Unit] = Try {

        isPixelInRange(x, y).get
        _data(x)(y) = p
    }

    def setARGB(x: Int, y: Int, a: Int, r: Int, g: Int, b: Int): Try[Unit] = Try {

        setPixel(x, y, ARGBToPixel(a, r, g, b)).get
    }

}
