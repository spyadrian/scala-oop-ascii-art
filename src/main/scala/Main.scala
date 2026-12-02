/**
 * Adrian Spycher
 *
 */

import Resource.Image
import UserInterface.CommandLineParser
import UserInterface.Operation.{ASCIIOperation, FilterOperation, InputOperation, Operation, OutputOperation}

object Main extends App {
    println

    var img: Image = new Image(Array())
    var ascii: StringBuilder = new StringBuilder
    var parser: CommandLineParser = new CommandLineParser

    val tryOp = parser.parse(args, img, ascii)

    if (tryOp.isFailure) {

        println(tryOp.failed.get.getMessage)
        println("Aborting the program.")
        sys.exit(1)
    }

    val (operations, warnings): (Seq[Operation], Seq[String]) = tryOp.get

    warnings.foreach(w => println("warning: " + w))

    for (o <- operations) {

        val res = o.execute()
        if (res.isFailure) {
            val e: Throwable = res.failed.get

            o match {
                case _: InputOperation =>
                    println(e.getMessage)
                    println("Aborting the program.")
                    sys.exit(1)

                case _: FilterOperation =>
                    println("warning:" + e.getMessage)
                    println("Ignoring the filter.")

                case _: ASCIIOperation =>
                    println(e.getMessage)
                    println("Aborting the program.")
                    sys.exit(1)

                case _: OutputOperation =>
                    println("warning:" + e.getMessage)
                    println("Aborting the output.")

                case _ =>
                    println(e.getMessage)
                    println("aborting the program")
                    sys.exit(1)
            }
        }

    }
}