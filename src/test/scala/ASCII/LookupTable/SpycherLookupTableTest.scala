package ASCII.LookupTable

import org.scalatest.funsuite.AnyFunSuiteLike

class SpycherLookupTableTest extends AnyFunSuiteLike {

    test("Creating a SpycherLookupTable") {

        val slt: LookupTable = new SpycherLookupTable

        assert(slt.table == "@*Ou(-. ")
        assert(slt.length == 8)
    }

    test("Getting some char") {

        val slt: LookupTable = new SpycherLookupTable

        assert(slt.getChar(0).isSuccess)
        assert(slt.getChar(103).isSuccess)
        assert(slt.getChar(152).isSuccess)
        assert(slt.getChar(255).isSuccess)

        assert(slt.getChar(0).get == '@')
        assert(slt.getChar(42).get == '@')
        assert(slt.getChar(102).get == '@')

        assert(slt.getChar(103).get == '*')
        assert(slt.getChar(113).get == 'O')
        assert(slt.getChar(123).get == 'u')
        assert(slt.getChar(132).get == '(')
        assert(slt.getChar(142).get == '-')
        assert(slt.getChar(152).get == '.')

        assert(slt.getChar(153).get == ' ')
        assert(slt.getChar(201).get == ' ')
        assert(slt.getChar(255).get == ' ')

        assertThrows[IllegalArgumentException](slt.getChar(-1).get)
        assertThrows[IllegalArgumentException](slt.getChar(256).get)
    }

}
