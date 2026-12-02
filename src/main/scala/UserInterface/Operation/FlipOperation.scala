package UserInterface.Operation

import scala.util.Try
import Resource.Image
import Resource.Filter.FlipFilter

/**
 * Represents an operation to flip an Image along a specified axis.
 *
 * @param img      The Image instance to be flipped.
 * @param axeParam The parameter indicating the axis ('x' or 'y') along which the Image will be flipped.
 */
class FlipOperation(var img: Image, axeParam: String) extends FilterOperation {

    def execute(): Try[Unit] = Try {

        if (axeParam.length != 1)
            throw new IllegalArgumentException("The axe provide for the Flip filter is not normalised. The filter will be ignored.")
        else
            img.data = new FlipFilter(axeParam(0), img).data
    }
}
