package UserInterface.Operation

import ASCII.Saver.ASCIISaver
import scala.util.{Success, Try}

/**
 * Represents an operation to print ASCII content.
 *
 * @param ascii The StringBuilder containing ASCII content to be printed.
 */
class PrintOutputOperation(var ascii: StringBuilder) extends OutputOperation {

    def execute(): Try[Unit] = Success(ASCIISaver.printASCII(ascii))
}
