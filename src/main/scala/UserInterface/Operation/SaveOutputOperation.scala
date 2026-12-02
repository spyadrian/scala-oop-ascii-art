package UserInterface.Operation

import java.io.File
import scala.util.Try
import ASCII.Saver.ASCIISaver

/**
 * Represents an operation to save ASCII content to a specified path.
 *
 * @param ascii     The StringBuilder containing ASCII content to be saved.
 * @param pathParam The parameter indicating the path where the ASCII content will be saved.
 */
class SaveOutputOperation(var ascii: StringBuilder, pathParam: String) extends OutputOperation {

    def execute(): Try[Unit] = Try { ASCIISaver.saveASCII(ascii, new File(pathParam)).get }
}
