package ASCII.LookupTable

import org.scalatest.funsuite.AnyFunSuiteLike
import scala.util.Try

class LookupTableFactoryTest extends AnyFunSuiteLike {

    test("Getting a BourkesLookupTable") {

        val blt: Try[LookupTable] = LookupTableFactory.getLookupTable("bourkes", "")

        assert(blt.isSuccess)
        assert(blt.get.isInstanceOf[BourkesLookupTable])
    }

    test("Getting a SpycherLookupTable") {

        val slt: Try[LookupTable] = LookupTableFactory.getLookupTable("spycher", "")

        assert(slt.isSuccess)
        assert(slt.get.isInstanceOf[SpycherLookupTable])
    }

    test("Getting a CustomLookupTable") {

        val clt: Try[LookupTable] = LookupTableFactory.getLookupTable("custom", "0123456789")

        assert(clt.isSuccess)
        assert(clt.get.isInstanceOf[CustomLookupTable])

        assert(clt.get.table == "0123456789")
    }

    test("Getting a CustomLookupTable with no characters") {

        val nlt: Try[LookupTable] = LookupTableFactory.getLookupTable("custom", "")

        assert(nlt.isFailure)
        assertThrows[IllegalArgumentException](nlt.get)
    }

    test("Getting a-non existing lookup table") {

        val nlt: Try[LookupTable] = LookupTableFactory.getLookupTable("_something_", null)

        assert(nlt.isFailure)
        assertThrows[UnsupportedOperationException](nlt.get)
    }

}
