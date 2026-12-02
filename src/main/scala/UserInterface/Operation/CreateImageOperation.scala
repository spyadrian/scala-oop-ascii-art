package UserInterface.Operation

import Resource.Image
import Resource.Loader.ImageLoader
import scala.util.Try

/**
 * Represents an operation to create an Image.
 *
 * @param img The Image instance to be created or used in the operation.
 */
class CreateImageOperation(var img: Image) extends InputOperation {

    def execute(): Try[Unit] = Try {

        img.data = ImageLoader.CreateRandomImage.data
    }
}
