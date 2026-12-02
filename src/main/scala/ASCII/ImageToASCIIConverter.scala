package ASCII

import Resource.Image
import Resource.Filter.GreyscaleFilter
import ASCII.LookupTable.LookupTable
import scala.util.Try

/**
 * Converts an Image to ASCII representation using a provided LookupTable.
 *
 * @param table The LookupTable used for character mapping.
 */
class ImageToASCIIConverter(table: LookupTable) extends ASCIIConverter[Image] {
    val lookUpTable: LookupTable = table

    private def pixelToARGB(p: Int): (Int, Int, Int, Int) = ((p >> 24) & 0xff, (p >> 16) & 0xff, (p >> 8) & 0xff, p & 0xff)

    def convert(img: Image): Try[StringBuilder] = Try {

        val greyImg: Image = new GreyscaleFilter(img)

        val ascii: StringBuilder = new StringBuilder(greyImg.height * greyImg.width)
        val data = greyImg.data

        for (y <- 0 until greyImg.height) {
            for (x <- 0 until greyImg.width) {

                val (_, grey, _, _) = pixelToARGB(data(x)(y))
                ascii.append(table.getChar(grey).get)
            }

            ascii.append('\n')
        }

        ascii
    }

}
