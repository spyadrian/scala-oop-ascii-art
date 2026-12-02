package UserInterface

import scala.util.Try
import Resource.Image
import UserInterface.Operation._

/**
 * Parses command-line arguments to extract and process inputs for an application.
 */
class CommandLineParser {

    def parse(args: Array[String], refImage: Image, refAscii: StringBuilder): Try[(Seq[Operation], Seq[String])] = Try {

        var argSeq = args.toSeq
        var operations: Seq[Operation] = Seq()
        var warnings: Seq[String] = Seq()

        // - handle errors -

        if (argSeq.count(p => p == "--image" || p == "--image-random") != 1)
            throw new IllegalArgumentException("No or to much input method has been precised.")

        if (argSeq.count(p => p == "--table" || p == "--custom-table") > 1)
            throw new IllegalArgumentException("To much lookup table has been precised.")

        // - handle warnings -

        if (argSeq.count(p => p == "--output-console" || p == "--output-file") == 0)
            warnings = warnings :+ "No output method has been selected, the process will still take place."

        if (argSeq.count(p => p == "--table" || p == "--custom-table") <= 0) {

            argSeq = argSeq :+ "--table" :+ "bourkes"
            warnings = warnings :+ "No lookup table has been precised, using the Bourke's one (default)."
        }

        // - handle command -

        val argsPaired = argSeq.sliding(2).toSeq :+ Seq(argSeq.last, "")
        for (argPair <- argsPaired) argPair match {

            // - input -
            case Seq("--image", path) =>
                operations = operations :+ new LoadImageOperation(refImage, path)
                argSeq = argSeq.diff(Seq("--image", path))

            case Seq("--image-random", _) =>
                operations = operations :+ new CreateImageOperation(refImage)
                argSeq = argSeq.diff(Seq("--image-random"))

            // - filter -
            case Seq("--invert", _) =>
                operations = operations :+ new InvertOperation(refImage)
                argSeq = argSeq.diff(Seq("--invert"))

            case Seq("--flip", axe) =>
                operations = operations :+ new FlipOperation(refImage, axe)
                argSeq = argSeq.diff(Seq("--flip", axe))

            case Seq("--brightness", value) =>
                operations = operations :+ new BrightnessOperation(refImage, value)
                argSeq = argSeq.diff(Seq("--brightness", value))

            // - ascii -
            case Seq("--table", name) =>
                operations = operations :+ new ASCIIConvertionOperation(refImage, refAscii, name, "")
                argSeq = argSeq.diff(Seq("--table", name))

            case Seq("--custom-table", characters) =>
                operations = operations :+ new ASCIIConvertionOperation(refImage, refAscii, "custom", characters)
                argSeq = argSeq.diff(Seq("--custom-table", characters))

            // - output -
            case Seq("--output-console", _) =>
                operations = operations :+ new PrintOutputOperation(refAscii)
                argSeq = argSeq.diff(Seq("--output-console"))

            case Seq("--output-file", path) =>
                operations = operations :+ new SaveOutputOperation(refAscii, path)
                argSeq = argSeq.diff(Seq("--output-file", path))

            case _ =>
        }

        // - handle remaining -
        if (argSeq.nonEmpty)
            argSeq.foreach(s => warnings = warnings :+ ("The \"" + s + "\" command was not recognized and was therefore ignored."))

        (operations.sorted, warnings)
    }
}
