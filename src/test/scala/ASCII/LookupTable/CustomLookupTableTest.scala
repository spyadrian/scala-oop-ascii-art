package ASCII.LookupTable

import org.scalatest.funsuite.AnyFunSuiteLike

class CustomLookupTableTest extends AnyFunSuiteLike {

    test("Creating a CustomLookupTable") {

        val clt: LookupTable = new CustomLookupTable("0123456789")

        assert(clt.table == "0123456789")
        assert(clt.length == 10)
    }

    test("Creating a CustomLookupTable with empty characters") {

        val clt: LookupTable = new CustomLookupTable("")

        assert(clt.table == "")
        assert(clt.length == 0)
    }

    test("Getting some char") {

        val clt: LookupTable = new CustomLookupTable("0123456789")

        assert(clt.getChar(25).isSuccess)
        assert(clt.getChar(50).isSuccess)
        assert(clt.getChar(75).isSuccess)
        assert(clt.getChar(100).isSuccess)
        assert(clt.getChar(125).isSuccess)
        assert(clt.getChar(150).isSuccess)
        assert(clt.getChar(175).isSuccess)
        assert(clt.getChar(200).isSuccess)
        assert(clt.getChar(225).isSuccess)
        assert(clt.getChar(250).isSuccess)

        assert(clt.getChar(25).get == '0')
        assert(clt.getChar(50).get == '1')
        assert(clt.getChar(75).get == '2')
        assert(clt.getChar(100).get == '3')
        assert(clt.getChar(125).get == '4')
        assert(clt.getChar(150).get == '5')
        assert(clt.getChar(175).get == '6')
        assert(clt.getChar(200).get == '7')
        assert(clt.getChar(225).get == '8')
        assert(clt.getChar(250).get == '9')

        assertThrows[IllegalArgumentException](clt.getChar(-1).get)
        assertThrows[IllegalArgumentException](clt.getChar(256).get)
    }

    test("Getting some char of a CustomLookUpTable without characters") {

        val clt: LookupTable = new CustomLookupTable("")

        assert(clt.getChar(25).isFailure)
        assert(clt.getChar(50).isFailure)
        assert(clt.getChar(75).isFailure)
        assert(clt.getChar(100).isFailure)
        assert(clt.getChar(125).isFailure)
        assert(clt.getChar(150).isFailure)

        assertThrows[IllegalArgumentException](clt.getChar(25).get)
        assertThrows[IllegalArgumentException](clt.getChar(50).get)
        assertThrows[IllegalArgumentException](clt.getChar(75).get)
        assertThrows[IllegalArgumentException](clt.getChar(100).get)
        assertThrows[IllegalArgumentException](clt.getChar(125).get)
        assertThrows[IllegalArgumentException](clt.getChar(150).get)
        assertThrows[IllegalArgumentException](clt.getChar(-1).get)
        assertThrows[IllegalArgumentException](clt.getChar(256).get)
    }
}
