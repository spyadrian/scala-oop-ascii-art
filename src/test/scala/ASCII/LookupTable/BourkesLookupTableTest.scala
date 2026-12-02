package ASCII.LookupTable

import org.scalatest.funsuite.AnyFunSuiteLike

class BourkesLookupTableTest extends AnyFunSuiteLike {

    test("Creating a BourkesLookupTable") {

        val blt: LookupTable = new BourkesLookupTable

        assert(blt.table == "$@B%8&WM#*oahkbdpqwmZO0QLCJUYXzcvunxrjft/\\|()1{}[]?-_+~<>i!lI;:,\"^`'. ")
        assert(blt.length == 70)
    }

    test("Getting some char") {

        val blt: LookupTable = new BourkesLookupTable

        assert(blt.getChar(0).isSuccess)
        assert(blt.getChar(255).isSuccess)

        assert(blt.getChar(42).isSuccess)
        assert(blt.getChar(69).isSuccess)
        assert(blt.getChar(171).isSuccess)
        assert(blt.getChar(222).isSuccess)

        assert(blt.getChar(0).get == '$')
        assert(blt.getChar(255).get == ' ')

        assert(blt.getChar(42).get == 'a')
        assert(blt.getChar(69).get == 'w')
        assert(blt.getChar(171).get == '{')
        assert(blt.getChar(222).get == 'I')

        assertThrows[IllegalArgumentException](blt.getChar(-1).get)
        assertThrows[IllegalArgumentException](blt.getChar(256).get)
    }

}
