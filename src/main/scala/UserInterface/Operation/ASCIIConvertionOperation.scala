package UserInterface.Operation

import scala.util.Try
import ASCII.ImageToASCIIConverter
import ASCII.LookupTable.{LookupTable, LookupTableFactory}
import Resource.Image

/**
 * Represents an operation for converting an Image to ASCII.
 *
 * @param img       The Image instance to be converted.
 * @param ascii     The StringBuilder to store the ASCII representation.
 * @param nameParam The name of the LookupTable for the operation.
 * @param charParam The character of the LookupTable for ASCII conversion.
 */
class ASCIIConvertionOperation(var img: Image, var ascii: StringBuilder, nameParam: String, charParam: String) extends ASCIIOperation {

    def execute(): Try[Unit] = Try {

        val table: LookupTable = LookupTableFactory.getLookupTable(nameParam, charParam).get
        val converter: ImageToASCIIConverter = new ImageToASCIIConverter(table)
        ascii.append(converter.convert(img).get)
    }

}
