package Resource.Filter

import org.scalatest.funsuite._
import Resource.Image

class BrightnessFilterTest extends AnyFunSuiteLike {

    val DATA_ARRAY: Array[Array[Int]] = Array(
        Array(0xFF000000, 0xFF010100, 0xFF020200, 0xFF030300, 0xFF040400, 0xFF050500, 0xFF060600, 0xFF070700, 0xFF080800, 0xFF090900),
        Array(0xFF101010, 0xFF111110, 0xFF121210, 0xFF131310, 0xFF141410, 0xFF151510, 0xFF161610, 0xFF171710, 0xFF181810, 0xFF191910),
        Array(0xFF202020, 0xFF212120, 0xFF222220, 0xFF232320, 0xFF242420, 0xFF252520, 0xFF262620, 0xFF272720, 0xFF282820, 0xFF292920),
        Array(0xFF303030, 0xFF313130, 0xFF323230, 0xFF333330, 0xFF343430, 0xFF353530, 0xFF363630, 0xFF373730, 0xFF383830, 0xFF393930),
        Array(0xFF404040, 0xFF414140, 0xFF424240, 0xFF434340, 0xFF444440, 0xFF454540, 0xFF464640, 0xFF474740, 0xFF484840, 0xFF494940),
        Array(0xFF505050, 0xFF515150, 0xFF525250, 0xFF535350, 0xFF545450, 0xFF555550, 0xFF565650, 0xFF575750, 0xFF585850, 0xFF595950),
        Array(0xFF606060, 0xFF616160, 0xFF626260, 0xFF636360, 0xFF646460, 0xFF656560, 0xFF666660, 0xFF676760, 0xFF686860, 0xFF696960),
        Array(0xFF707070, 0xFF717170, 0xFF727270, 0xFF737370, 0xFF747470, 0xFF757570, 0xFF767670, 0xFF777770, 0xFF787870, 0xFF797970),
        Array(0xFF808080, 0xFF818180, 0xFF828280, 0xFF838380, 0xFF848480, 0xFF858580, 0xFF868680, 0xFF878780, 0xFF888880, 0xFF898980),
        Array(0xFF909090, 0xFF919190, 0xFF929290, 0xFF939390, 0xFF949490, 0xFF959590, 0xFF969690, 0xFF979790, 0xFF989890, 0xFF999990),
    )

    test("Creating a new BrightnessFilter") {

        val img: Image = new BrightnessFilter(0, new Image(DATA_ARRAY))

        assert(img.data.isInstanceOf[Array[Array[Int]]])
        assert(img.getPixel(0, 4).isSuccess)
        assert(img.getARGB(3, 9).isSuccess)
        assert(img.getPixel(-2, 0).isFailure)
        assert(img.getPixel(0, -4).isFailure)
        assert(img.getARGB(0, 99).isFailure)
        assert(img.getARGB(99, 0).isFailure)

        assert(img.height == 10)
        assert(img.width == 10)
    }

    test("Getting some values with 0 of brightness") {

        val img: Image = new BrightnessFilter(0, new Image(DATA_ARRAY))

        val data = img.data
        val pixel = img.getPixel(2, 1)
        val argb = img.getARGB(6, 9)

        assert(data(0)(0) == 0xFF000000)
        assert(data(0)(9) == 0xFF080808)
        assert(data(9)(0) == 0xFF909090)
        assert(data(9)(9) == 0xFF989898)
        assert(data(4)(2) == 0xFF414141)
        assert(data(6)(9) == 0xFF686868)
        assert(data(2)(1) == 0xFF202020)
        assert(pixel.get == 0xFF202020)
        assert(argb.get._1 == 0xFF)
        assert(argb.get._2 == 0x68)
        assert(argb.get._3 == 0x68)
        assert(argb.get._4 == 0x68)
        assert(argb.get._3 == argb.get._3 && argb.get._3 == argb.get._4)
    }

    test("Getting some values with 100 of brightness") {

        val img: Image = new BrightnessFilter(100, new Image(DATA_ARRAY))

        val data = img.data
        val pixel = img.getPixel(2, 1)
        val argb = img.getARGB(6, 9)

        assert(data(0)(0) == 0xFF646464)
        assert(data(0)(9) == 0xFF6C6C6C)
        assert(data(9)(0) == 0xFFF4F4F4)
        assert(data(9)(9) == 0xFFFCFCFC)
        assert(data(4)(2) == 0xFFA5A5A5)
        assert(data(6)(9) == 0xFFCCCCCC)
        assert(data(2)(1) == 0xFF848484)
        assert(pixel.get == 0xFF848484)
        assert(argb.get._1 == 0xFF)
        assert(argb.get._2 == 0xCC)
        assert(argb.get._3 == argb.get._3 && argb.get._3 == argb.get._4)
    }

    test("Getting some values with -70 of brightness") {

        val img: Image = new BrightnessFilter(-70, new Image(DATA_ARRAY))

        val data = img.data
        val pixel = img.getPixel(2, 1)
        val argb = img.getARGB(6, 9)

        assert(data(0)(0) == 0xFF000000)
        assert(data(0)(9) == 0xFF000000)
        assert(data(9)(0) == 0xFF4A4A4A)
        assert(data(9)(9) == 0xFF525252)
        assert(data(4)(2) == 0xFF000000)
        assert(data(6)(9) == 0xFF222222)
        assert(data(2)(1) == 0xFF000000)
        assert(pixel.get == 0xFF000000)
        assert(argb.get._1 == 0xFF)
        assert(argb.get._2 == 0x22)
        assert(argb.get._3 == argb.get._3 && argb.get._3 == argb.get._4)
    }

    test("Getting some wrong values") {

        val img: Image = new BrightnessFilter(-70, new Image(DATA_ARRAY))

        assertThrows[IndexOutOfBoundsException](img.getPixel(-3, 2).get)
        assertThrows[IndexOutOfBoundsException](img.getPixel(3, -2).get)
        assertThrows[IndexOutOfBoundsException](img.getPixel(0, 199).get)
        assertThrows[IndexOutOfBoundsException](img.getPixel(532, 0).get)
        assertThrows[IndexOutOfBoundsException](img.getARGB(-64, 3).get)
        assertThrows[IndexOutOfBoundsException](img.getARGB(8, -34).get)
        assertThrows[IndexOutOfBoundsException](img.getARGB(3, 21).get)
        assertThrows[IndexOutOfBoundsException](img.getARGB(1344, 8).get)
    }
}
