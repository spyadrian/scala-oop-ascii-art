package Resource

import org.scalatest.funsuite._

class ImageTest extends AnyFunSuiteLike {

    val DATA_ARRAY: Array[Array[Int]] = Array(
        Array(0xFF000000, 0xFF010101, 0xFF020202, 0xFF030303, 0xFF040404, 0xFF050505, 0xFF060606, 0xFF070707, 0xFF080808, 0xFF090909),
        Array(0xFF101010, 0xFF111111, 0xFF121212, 0xFF131313, 0xFF141414, 0xFF151515, 0xFF161616, 0xFF171717, 0xFF181818, 0xFF191919),
        Array(0xFF202020, 0xFF212121, 0xFF222222, 0xFF232323, 0xFF242424, 0xFF252525, 0xFF262626, 0xFF272727, 0xFF282828, 0xFF292929),
        Array(0xFF303030, 0xFF313131, 0xFF323232, 0xFF333333, 0xFF343434, 0xFF353535, 0xFF363636, 0xFF373737, 0xFF383838, 0xFF393939),
        Array(0xFF404040, 0xFF414141, 0xFF424242, 0xFF434343, 0xFF444444, 0xFF454545, 0xFF464646, 0xFF474747, 0xFF484848, 0xFF494949),
        Array(0xFF505050, 0xFF515151, 0xFF525252, 0xFF535353, 0xFF545454, 0xFF555555, 0xFF565656, 0xFF575757, 0xFF585858, 0xFF595959),
        Array(0xFF606060, 0xFF616161, 0xFF626262, 0xFF636363, 0xFF646464, 0xFF656565, 0xFF666666, 0xFF676767, 0xFF686868, 0xFF696969),
        Array(0xFF707070, 0xFF717171, 0xFF727272, 0xFF737373, 0xFF747474, 0xFF757575, 0xFF767676, 0xFF777777, 0xFF787878, 0xFF797979),
        Array(0xFF808080, 0xFF818181, 0xFF828282, 0xFF838383, 0xFF848484, 0xFF858585, 0xFF868686, 0xFF878787, 0xFF888888, 0xFF898989),
        Array(0xFF909090, 0xFF919191, 0xFF929292, 0xFF939393, 0xFF949494, 0xFF959595, 0xFF969696, 0xFF979797, 0xFF989898, 0xFF999999),
    )

    test("Creating a new Image") {

        val img: Image = new Image(DATA_ARRAY)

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

    test("Getting some values") {

        val img: Image = new Image(DATA_ARRAY)

        val data = img.data
        val pixel = img.getPixel(2, 1)
        val argb = img.getARGB(6, 9)

        assert(data(0)(0) == 0xFF000000)
        assert(data(0)(9) == 0xFF090909)
        assert(data(9)(0) == 0xFF909090)
        assert(data(9)(9) == 0xFF999999)
        assert(data(4)(2) == 0xFF424242)
        assert(data(6)(9) == 0xFF696969)
        assert(data(2)(1) == 0xFF212121)
        assert(pixel.get == 0xFF212121)
        assert(argb.get._1 == 0xFF)
        assert(argb.get._2 == 0x69)
        assert(argb.get._3 == 0x69)
        assert(argb.get._4 == 0x69)
    }

    test("Getting some wrong values") {

        val img: Image = new Image(DATA_ARRAY)

        assertThrows[IndexOutOfBoundsException](img.getPixel(-3, 2).get)
        assertThrows[IndexOutOfBoundsException](img.getPixel(3, -2).get)
        assertThrows[IndexOutOfBoundsException](img.getPixel(0, 199).get)
        assertThrows[IndexOutOfBoundsException](img.getPixel(532, 0).get)
        assertThrows[IndexOutOfBoundsException](img.getARGB(-64, 3).get)
        assertThrows[IndexOutOfBoundsException](img.getARGB(8, -34).get)
        assertThrows[IndexOutOfBoundsException](img.getARGB(3, 21).get)
        assertThrows[IndexOutOfBoundsException](img.getARGB(1344, 8).get)
    }


    test("Setting some values") {

        val img: Image = new Image(DATA_ARRAY)

        var data = img.data
        var pixel = img.getPixel(4, 2)
        var argb = img.getARGB(2, 1)

        assert(data(0)(0) == 0xFF000000)
        assert(data(9)(9) == 0xFF999999)
        assert(data(5)(5) == 0xFF555555)
        assert(pixel.get == 0xFF424242)
        assert(argb.get._1 == 0xFF)
        assert(argb.get._2 == 0x21)
        assert(argb.get._3 == 0x21)
        assert(argb.get._4 == 0x21)

        img.setPixel(0, 0, 0xFF012345)
        img.setPixel(9, 9, 0xFF678910)
        img.setPixel(5, 5, 0xFFABCDEF)
        img.setPixel(4, 2, 0xFF987654)
        img.setARGB(2, 1, 42, 24, 12, 21)

        data = img.data
        pixel = img.getPixel(4, 2)
        argb = img.getARGB(2, 1)

        assert(data(0)(0) == 0xFF012345)
        assert(data(9)(9) == 0xFF678910)
        assert(data(5)(5) == 0xFFABCDEF)
        assert(pixel.get == 0xFF987654)
        assert(argb.get._1 == 42)
        assert(argb.get._2 == 24)
        assert(argb.get._3 == 12)
        assert(argb.get._4 == 21)
    }

    test("Setting some wrong values") {

        val img: Image = new Image(DATA_ARRAY)

        assertThrows[IndexOutOfBoundsException](img.setPixel(-3, 2, 0).get)
        assertThrows[IndexOutOfBoundsException](img.setPixel(3, -2, 0).get)
        assertThrows[IndexOutOfBoundsException](img.setPixel(0, 199, 0).get)
        assertThrows[IndexOutOfBoundsException](img.setPixel(532, 0, 0).get)
        assertThrows[IndexOutOfBoundsException](img.setARGB(-64, 3, 0, 0, 0, 0).get)
        assertThrows[IndexOutOfBoundsException](img.setARGB(8, -34, 0, 0, 0, 0).get)
        assertThrows[IndexOutOfBoundsException](img.setARGB(3, 21, 0, 0, 0, 0).get)
        assertThrows[IndexOutOfBoundsException](img.setARGB(1344, 8, 0, 0, 0, 0).get)
    }

    test("Setting all values") {

        val newData : Array[Array[Int]] = Array(
            Array(0xFF999999, 0xFF989898, 0xFF979797),
            Array(0xFF898989, 0xFF888888, 0xFF878787),
            Array(0xFF797979, 0xFF787878, 0xFF777777),
            Array(0xFF696969, 0xFF686868, 0xFF676767),
            Array(0xFF595959, 0xFF585858, 0xFF575757),
        )

        val img: Image = new Image(DATA_ARRAY)
        img.data = newData

        assert(img.data.isInstanceOf[Array[Array[Int]]])
        assert(img.getPixel(0, 2).isSuccess)
        assert(img.getARGB(4, 1).isSuccess)
        assert(img.getPixel(-2, 0).isFailure)
        assert(img.getPixel(0, -4).isFailure)
        assert(img.getARGB(0, 99).isFailure)
        assert(img.getARGB(99, 0).isFailure)

        assert(img.height == 3)
        assert(img.width == 5)
    }
}
