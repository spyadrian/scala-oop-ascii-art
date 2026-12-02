package Resource.Loader

import java.awt.image.BufferedImage
import java.io.{File, FileNotFoundException}
import javax.imageio.ImageIO
import scala.util.{Random, Try}
import Resource._

/**
 * Object responsible for loading Image resources.
 * Implements ResourceLoader to load Image instances.
 * Using Factory design pattern.
 */
object ImageLoader extends ResourceLoader[Image] {

    private val MAX_RANDOM_WIDTH: Int = 750
    private val MAX_RANDOM_HEIGHT: Int = 750

    private val MIN_RANDOM_WIDTH: Int = 5
    private val MIN_RANDOM_HEIGHT: Int = 5

    private def BufferToArray(buf: BufferedImage): Array[Array[Int]] = {

        val width = buf.getWidth
        val height = buf.getHeight

        val arr: Array[Array[Int]] = Array.ofDim[Int](width, height)

        for (x <- 0 until width)
            arr(x) = buf.getRGB(x, 0, 1, height, null, 0, 1) // Fetch column data

        arr
    }

    private def canLoad(f: File): Boolean = f.isFile && f.exists && f.canRead

    def load(f: File): Try[Image] = Try {

        if (!canLoad(f))
            throw new FileNotFoundException("The file provided cannot be loaded.")

        val extension = f.getName.split("\\.").last
        extension match {
            case "jpg" => new Image(BufferToArray(ImageIO.read(f)))
            case "png" => new Image(BufferToArray(ImageIO.read(f)))
            case _ => throw new UnsupportedOperationException("The file type is not supported.")
        }

    }

    def CreateRandomImage: Image = {

        var width = Random.nextInt(MAX_RANDOM_WIDTH + 1)
        if (width < MIN_RANDOM_WIDTH) width = MIN_RANDOM_WIDTH
        var height = Random.nextInt(MAX_RANDOM_HEIGHT + 1)
        if (height < MIN_RANDOM_HEIGHT) height = MIN_RANDOM_HEIGHT

        val arr = Array.ofDim[Int](width, height)

        for {
            i <- 0 until width
            j <- 0 until height
        } {
            arr(i)(j) = Random.nextInt
        }

        new Image(arr)
    }

}
