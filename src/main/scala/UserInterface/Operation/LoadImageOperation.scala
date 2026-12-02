package UserInterface.Operation

import java.io.File
import scala.util.Try
import Resource.Image
import Resource.Loader.ImageLoader

/**
 * Represents an operation to load an Image from a specified path.
 *
 * @param img       The Image instance to be loaded or used in the operation.
 * @param pathParam The parameter indicating the path from which to load the Image.
 */
class LoadImageOperation(var img: Image, pathParam: String) extends InputOperation {

    def execute(): Try[Unit] = Try {
        img.data = ImageLoader.load(new File(pathParam)).get.data
    }

}
