package UserInterface.Operation

import scala.util.Try
import Resource.Image
import Resource.Filter.InvertFilter

/**
 * Represents an operation to invert colors in an Image.
 *
 * @param img The Image instance on which color inversion is applied.
 */
class InvertOperation(var img: Image) extends FilterOperation {

    def execute(): Try[Unit] = Try {

        img.data = new InvertFilter(img).data
    }
}
