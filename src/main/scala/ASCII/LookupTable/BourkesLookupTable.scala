package ASCII.LookupTable

import scala.util.Try

/**
 * Represents the Bourkes' LookupTable  used for ASCII character mapping.
 */
class BourkesLookupTable extends LookupTable {
    private val _table: String = "$@B%8&WM#*oahkbdpqwmZO0QLCJUYXzcvunxrjft/\\|()1{}[]?-_+~<>i!lI;:,\"^`'. "

    def table: String = _table
    def length: Int = _table.length


    protected def isValueConform(value: Int): Try[Unit] = Try {
        if (value < 0 || value > 255)
            throw new IllegalArgumentException("The value is out of range.")
    }

    protected def getIndex(value: Int): Try[Int] = Try {

        isValueConform(value).get
        Math.floor(value.toDouble / 256.0 * length.toDouble).toInt
    }


    def getChar(value: Int): Try[Char] = Try { table(getIndex(value).get) }
}
