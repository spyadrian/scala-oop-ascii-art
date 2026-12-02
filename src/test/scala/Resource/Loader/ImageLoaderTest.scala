package Resource.Loader

import org.scalatest.funsuite._

import java.io.{File, FileNotFoundException}
import Resource.Image

class ImageLoaderTest extends AnyFunSuiteLike {

    val RESOURCE_PATH = "../../resources/"

    test("Loading a JPG file") {
        val filename = "sampleJPG_100x100.jpg"

        val resourcePath = getClass.getResource(RESOURCE_PATH + filename).getPath
        val image = ImageLoader.load(new File(resourcePath))

        assert(image.get.isInstanceOf[Image])
    }

    test("Loading a PNG file") {
        val filename = "samplePNG_100x100.png"

        val resourcePath = getClass.getResource(RESOURCE_PATH + filename).getPath
        val image = ImageLoader.load(new File(resourcePath))

        assert(image.get.isInstanceOf[Image])
    }

    test("Creating random") {

        val image = ImageLoader.CreateRandomImage

        assert(image.isInstanceOf[Image])
        assert(image.data.isInstanceOf[Array[Array[Int]]])
        assert(image.getPixel(0, 4).isSuccess)
        assert(image.getARGB(3, 2).isSuccess)
        assert(image.getPixel(-2, 0).isFailure)
        assert(image.getPixel(0, -4).isFailure)
        assert(image.getARGB(0, 999).isFailure)
        assert(image.getARGB(999, 0).isFailure)
    }

    test("Loading a unsupported type file") {
        val filename = "sampleBMP_100x100.bmp"

        val resourcePath = getClass.getResource(RESOURCE_PATH + filename).getPath
        val image = ImageLoader.load(new File(resourcePath))

        assertThrows[UnsupportedOperationException](image.get)
    }

    test("Loading an unexisting type file") {
        val filename = "_something_"
        val image = ImageLoader.load(new File(filename))

        assertThrows[FileNotFoundException](image.get)
    }
}
