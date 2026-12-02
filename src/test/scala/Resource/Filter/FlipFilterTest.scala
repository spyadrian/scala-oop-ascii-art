package Resource.Filter

import org.scalatest.funsuite._
import Resource.Image

class FlipFilterTest extends AnyFunSuiteLike {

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

    test("Creating a new FlipFilter with axe x") {

        val img: Image = new FlipFilter('x', new Image(DATA_ARRAY))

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

    test("Creating a new FlipFilter with axe y") {

        val img: Image = new FlipFilter('y', new Image(DATA_ARRAY))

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

    test("Creating a new FlipFilter with an unsupported axe") {

        val img: Image = new FlipFilter('0', new Image(DATA_ARRAY))

        assertThrows[UnsupportedOperationException](img.data)
        assertThrows[UnsupportedOperationException](img.getARGB(23, 42).get)
        assert(img.getPixel(0, 4).isFailure)
        assert(img.getARGB(3, 9).isFailure)
        assert(img.getPixel(0, 4).isFailure)
        assert(img.getARGB(3, 9).isFailure)
        assert(img.getPixel(-2, 0).isFailure)
        assert(img.getPixel(0, -4).isFailure)
        assert(img.getARGB(0, 99).isFailure)
        assert(img.getARGB(99, 0).isFailure)

        assert(img.height == 10)
        assert(img.width == 10)
    }

    test("Getting some values with a flip on axe x") {

        val img: Image = new FlipFilter('x', new Image(DATA_ARRAY))

        val data = img.data
        val pixel = img.getPixel(2, 1)
        val argb = img.getARGB(6, 9)

        assert(data(0)(0) == 0xFF090900)
        assert(data(0)(9) == 0xFF000000)
        assert(data(9)(0) == 0xFF999990)
        assert(data(9)(9) == 0xFF909090)
        assert(data(4)(2) == 0xFF474740)
        assert(data(6)(9) == 0xFF606060)
        assert(data(2)(1) == 0xFF282820)
        assert(pixel.get == 0xFF282820)
        assert(argb.get._1 == 0xFF)
        assert(argb.get._2 == 0x60)
        assert(argb.get._3 == 0x60)
        assert(argb.get._4 == 0x60)
    }

    test("Getting some values with a flip on axe y") {

        val img: Image = new FlipFilter('y', new Image(DATA_ARRAY))

        val data = img.data
        val pixel = img.getPixel(2, 1)
        val argb = img.getARGB(6, 9)

        assert(data(0)(0) == 0xFF909090)
        assert(data(0)(9) == 0xFF999990)
        assert(data(9)(0) == 0xFF000000)
        assert(data(9)(9) == 0xFF090900)
        assert(data(4)(2) == 0xFF525250)
        assert(data(6)(9) == 0xFF393930)
        assert(data(2)(1) == 0xFF717170)
        assert(pixel.get == 0xFF717170)
        assert(argb.get._1 == 0xFF)
        assert(argb.get._2 == 0x39)
        assert(argb.get._3 == 0x39)
        assert(argb.get._4 == 0x30)
    }

    test("Getting some wrong values") {

        val img: Image = new FlipFilter('y', new Image(DATA_ARRAY))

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
