package UserInterface

import org.scalatest.funsuite.AnyFunSuiteLike
import UserInterface.Operation._
import Resource.Image

import scala.util.Try

class CommandLineParserTest extends AnyFunSuiteLike {

    test("Parse all possible arguments correctly, type I") {

        val args: Array[String] = Array("--image", "path", "--invert", "--flip", "axis", "--brightness", "value", "--table", "bourkes", "--output-console", "--output-file", "path")
        val parser: CommandLineParser = new CommandLineParser

        val (operations, warnings): (Seq[Operation], Seq[String]) = parser.parse(args, new Image(Array(Array())), new StringBuilder).get

        assert(operations.length == 7)
        assert(operations.count(p => p.isInstanceOf[LoadImageOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[InvertOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[FlipOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[BrightnessOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[ASCIIConvertionOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[PrintOutputOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[SaveOutputOperation]) == 1)

        assert(warnings.isEmpty)
    }

    test("Parse all possible arguments correctly, type II") {

        val args: Array[String] = Array("--image-random", "--invert", "--flip", "axis", "--brightness", "value", "--custom-table", "characters", "--output-console", "--output-file", "path")
        val parser: CommandLineParser = new CommandLineParser

        val (operations, warnings): (Seq[Operation], Seq[String]) = parser.parse(args, new Image(Array(Array())), new StringBuilder).get

        assert(operations.length == 7)
        assert(operations.count(p => p.isInstanceOf[CreateImageOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[InvertOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[FlipOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[BrightnessOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[ASCIIConvertionOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[PrintOutputOperation]) == 1)
        assert(operations.count(p => p.isInstanceOf[SaveOutputOperation]) == 1)

        assert(warnings.isEmpty)
    }

    test("Parse with two input args") {

        val args: Array[String] = Array("--image-random", "--image", "path", "...")
        val parser: CommandLineParser = new CommandLineParser

        val tryParse: Try[(Seq[Operation], Seq[String])] = parser.parse(args, new Image(Array(Array())), new StringBuilder)

        assert(tryParse.isFailure)
        assertThrows[IllegalArgumentException](tryParse.get)
    }

    test("Parse with two \"--image\" input args") {

        val args: Array[String] = Array("--image", "path", "--image", "path", "...")
        val parser: CommandLineParser = new CommandLineParser

        val tryParse: Try[(Seq[Operation], Seq[String])] = parser.parse(args, new Image(Array(Array())), new StringBuilder)

        assert(tryParse.isFailure)
        assertThrows[IllegalArgumentException](tryParse.get)
    }

    test("Parse with two \"--image-random\" input args") {

        val args: Array[String] = Array("--image-random", "--image-random", "...")
        val parser: CommandLineParser = new CommandLineParser

        val tryParse: Try[(Seq[Operation], Seq[String])] = parser.parse(args, new Image(Array(Array())), new StringBuilder)

        assert(tryParse.isFailure)
        assertThrows[IllegalArgumentException](tryParse.get)
    }

    test("Parse with two lookup table args") {

        val args: Array[String] = Array("--image", "path", "--table", "bourkes", "--custom-table", "...")
        val parser: CommandLineParser = new CommandLineParser

        val tryParse: Try[(Seq[Operation], Seq[String])] = parser.parse(args, new Image(Array(Array())), new StringBuilder)

        assert(tryParse.isFailure)
        assertThrows[IllegalArgumentException](tryParse.get)
    }

    test("Parse with two \"--table\" lookup table args") {

        val args: Array[String] = Array("--image", "path", "--table", "bourkes", "--table", "spycher", "...")
        val parser: CommandLineParser = new CommandLineParser

        val tryParse: Try[(Seq[Operation], Seq[String])] = parser.parse(args, new Image(Array(Array())), new StringBuilder)

        assert(tryParse.isFailure)
        assertThrows[IllegalArgumentException](tryParse.get)
    }

    test("Parse with two \"--custom-table\" lookup table args") {

        val args: Array[String] = Array("--image", "path", "--custom-table", "012", "--custom-table", "abc", "...")
        val parser: CommandLineParser = new CommandLineParser

        val tryParse: Try[(Seq[Operation], Seq[String])] = parser.parse(args, new Image(Array(Array())), new StringBuilder)

        assert(tryParse.isFailure)
        assertThrows[IllegalArgumentException](tryParse.get)
    }

    test("Parse with no output args") {

        val args: Array[String] = Array("--image", "path", "--invert", "--table", "bourkes")
        val parser: CommandLineParser = new CommandLineParser

        val (operations, warnings): (Seq[Operation], Seq[String]) = parser.parse(args, new Image(Array(Array())), new StringBuilder).get

        assert(operations.length == 3)
        assert(warnings.length == 1)
        assert(warnings.head == "No output method has been selected, the process will still take place.")
    }

    test("Parse with no lookup table args") {

        val args: Array[String] = Array("--image", "path", "--invert", "--output-console")
        val parser: CommandLineParser = new CommandLineParser

        val (operations, warnings): (Seq[Operation], Seq[String]) = parser.parse(args, new Image(Array(Array())), new StringBuilder).get

        assert(operations.length == 4)
        assert(operations.count(p => p.isInstanceOf[ASCIIConvertionOperation]) == 1)
        assert(warnings.length == 1)
        assert(warnings.head == "No lookup table has been precised, using the Bourke's one (default).")
    }

    test("Parse with mendatory arguments and random arguments") {

        val args: Array[String] = Array("--image", "path", "--table", "bourkes", "--output-console", "abc", "def", "012", "345")
        val parser: CommandLineParser = new CommandLineParser

        val (operations, warnings): (Seq[Operation], Seq[String]) = parser.parse(args, new Image(Array(Array())), new StringBuilder).get

        assert(operations.length == 3)
        assert(warnings.length == 4)
        assert(warnings.head == "The \"abc\" command was not recognized and was therefore ignored.")
        assert(warnings(1) == "The \"def\" command was not recognized and was therefore ignored.")
        assert(warnings(2) == "The \"012\" command was not recognized and was therefore ignored.")
        assert(warnings(3) == "The \"345\" command was not recognized and was therefore ignored.")
    }

}
