package UserInterface.Operation

import scala.util.{Failure, Success, Try}
import Resource.Filter.BrightnessFilter
import Resource.Image

/**
 * Represents an operation to adjust the brightness of an Image.
 *
 * @param img             The Image instance on which the brightness adjustment is applied.
 * @param brightnessParam The parameter indicating the brightness adjustment.
 */
class BrightnessOperation(var img: Image, brightnessParam: String) extends FilterOperation {

    def execute(): Try[Unit] = Try {

        Try { brightnessParam.toInt } match {
            case Success(b) => img.data = new BrightnessFilter(b, img).data
            case Failure(_) => throw new NumberFormatException("The value provide for the brightness filter don't have the approriate format.")
        }
    }
}
