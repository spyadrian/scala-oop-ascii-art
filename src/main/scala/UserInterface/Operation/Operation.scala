package UserInterface.Operation

import scala.util.Try

/**
 * Abstract class representing an operation.
 * Implements Comparable to allow comparison between operations.
 * Using Command design Pattern.
 */
abstract class Operation extends Comparable[Operation]{

    val priority: Int

    def execute(): Try[Unit]

    override def compareTo(o: Operation): Int = priority.compareTo(o.priority)
}
