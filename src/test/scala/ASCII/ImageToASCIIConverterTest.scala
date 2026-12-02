package ASCII

import org.scalatest.funsuite.AnyFunSuiteLike
import ASCII.LookupTable._
import Resource.Image

class ImageToASCIIConverterTest extends AnyFunSuiteLike {

    val CUSTOM_TABLE_CHARACTERS = "0123456789"

    val DATA_ARRAY: Array[Array[Int]] = Array(
        Array(0xFF000000, 0xFF444444, 0xFF666666),
        Array(0xFF888888, 0xFFAAAAAA, 0xFFCCCCCC),
        Array(0xFFDDDDDD, 0xFFEEEEEE, 0xFFFFFFFF),
    )

    test("Creating a ImageToASCIIConverter with a BourkesLookupTable") {

        val converter: ImageToASCIIConverter = new ImageToASCIIConverter(new BourkesLookupTable)

        assert(converter.isInstanceOf[ImageToASCIIConverter])
        assert(converter.lookUpTable.isInstanceOf[BourkesLookupTable])
    }

    test("Creating a ImageToASCIIConverter with a SpycherLookupTable") {

        val converter: ImageToASCIIConverter = new ImageToASCIIConverter(new SpycherLookupTable)

        assert(converter.isInstanceOf[ImageToASCIIConverter])
        assert(converter.lookUpTable.isInstanceOf[SpycherLookupTable])
    }

    test("Creating a ImageToASCIIConverter with a CustomLookupTable") {

        val converter: ImageToASCIIConverter = new ImageToASCIIConverter(new CustomLookupTable(CUSTOM_TABLE_CHARACTERS))

        assert(converter.isInstanceOf[ImageToASCIIConverter])
        assert(converter.lookUpTable.isInstanceOf[CustomLookupTable])
    }

    test("Converting an Image with a BourkesLookupTable") {

        val img = new Image(DATA_ARRAY)
        val converter: ImageToASCIIConverter = new ImageToASCIIConverter(new BourkesLookupTable)
        val tryAscii = converter.convert(img)

        assert(tryAscii.isSuccess)

        val ascii = tryAscii.get

        assert(ascii.length == 12)
        assert(ascii(0) == '$')
        assert(ascii(1) == 'j')
        assert(ascii(2) == 'I')
        assert(ascii(3) == '\n')
        assert(ascii(4) == 'w')
        assert(ascii(5) == '{')
        assert(ascii(6) == '^')
        assert(ascii(7) == '\n')
        assert(ascii(8) == 'U')
        assert(ascii(9) == '<')
        assert(ascii(10) == ' ')
        assert(ascii(11) == '\n')
    }

    test("Converting an Image with a SpycherLookupTable") {

        val data: Array[Array[Int]] = Array(
            Array(0xFF000000, 0xFF666666, 0xFF707070),
            Array(0xFF717171, 0xFF808080, 0xFF909090),
            Array(0xFF989898, 0xFF999999, 0xFFFFFFFF),
        )

        val img = new Image(data)
        val converter: ImageToASCIIConverter = new ImageToASCIIConverter(new SpycherLookupTable)
        val tryAscii = converter.convert(img)

        assert(tryAscii.isSuccess)

        val ascii = tryAscii.get

        assert(ascii.length == 12)
        assert(ascii(0) == '@')
        assert(ascii(1) == 'O')
        assert(ascii(2) == '.')
        assert(ascii(3) == '\n')
        assert(ascii(4) == '@')
        assert(ascii(5) == 'u')
        assert(ascii(6) == ' ')
        assert(ascii(7) == '\n')
        assert(ascii(8) == 'O')
        assert(ascii(9) == '-')
        assert(ascii(10) == ' ')
        assert(ascii(11) == '\n')
    }

    test("Converting an Image with a CustomLookupTable") {

        val img = new Image(DATA_ARRAY)
        val converter: ImageToASCIIConverter = new ImageToASCIIConverter(new CustomLookupTable(CUSTOM_TABLE_CHARACTERS))
        val tryAscii = converter.convert(img)

        assert(tryAscii.isSuccess)

        val ascii = tryAscii.get

        assert(ascii.length == 12)
        assert(ascii(0) == '0')
        assert(ascii(1) == '5')
        assert(ascii(2) == '8')
        assert(ascii(3) == '\n')
        assert(ascii(4) == '2')
        assert(ascii(5) == '6')
        assert(ascii(6) == '9')
        assert(ascii(7) == '\n')
        assert(ascii(8) == '3')
        assert(ascii(9) == '7')
        assert(ascii(10) == '9')
        assert(ascii(11) == '\n')
    }

    test("Converting an Image with a wrong CustomLookupTable") {

        val img = new Image(DATA_ARRAY)
        val converter: ImageToASCIIConverter = new ImageToASCIIConverter(new CustomLookupTable(""))
        val tryAscii = converter.convert(img)

        assert(tryAscii.isFailure)
        assertThrows[IllegalArgumentException](tryAscii.get)
    }
}
