package ASCII

import ASCII.LookupTable.LookupTable
import scala.util.Try

/**
 * A trait representing an ASCII converter for a generic type T.
 * Defines methods for converting between ASCII-related data and a specific type.
 *
 * @tparam T The generic type for conversion.
 */
trait ASCIIConverter[T] {
    val lookUpTable: LookupTable

    def convert(t: T): Try[StringBuilder]
}
