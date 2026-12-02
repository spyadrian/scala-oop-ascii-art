package ASCII.LookupTable

import scala.util.Try

/**
 * Represents a custom lookup table used for character mapping.
 *
 * @param characters The string containing the characters for the lookup table.
 */
class CustomLookupTable(characters: String) extends LookupTable {
    private val _table: String = characters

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


    def getChar(value: Int): Try[Char] = Try {

        if (length == 0)
            throw new IllegalArgumentException("The CustomLookupTable don't have any characters in his table.")

        table(getIndex(value).get)
    }
}
