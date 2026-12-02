package ASCII.LookupTable

import scala.util.Try

/**
 * A trait representing a lookup table used for character mapping.
 */
trait LookupTable {

    def table: String
    def length: Int

    protected def isValueConform(value: Int): Try[Unit]
    protected def getIndex(value: Int): Try[Int]
    def getChar(value: Int): Try[Char]

}
