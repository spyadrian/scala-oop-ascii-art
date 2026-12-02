package ASCII.LookupTable

import scala.util.Try

/**
 * Represents the Bourkes' LookupTable  used for ASCII character mapping.
 */
class SpycherLookupTable extends LookupTable {
    private val _table: String = "@*Ou(-. "

    def table: String = _table
    def length: Int = _table.length

    
    protected def isValueConform(value: Int): Try[Unit] = Try {
        if (value < 0 || value > 255)
            throw new IllegalArgumentException("The value is out of range.")
    }

    protected def getIndex(value: Int): Try[Int] = Try {

        isValueConform(value).get

        if (value <= 102)
            0
        else if (value >= 153)
            length - 1
        else
            Math.floor((value.toDouble - 103.0) / 51.0 * 6.0).toInt + 1
    }


    def getChar(value: Int): Try[Char] = Try { table(getIndex(value).get) }
}
