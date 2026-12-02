package Resource.Loader

import java.io.File
import scala.util.Try

/**
 * A trait representing a resource loader for a generic type T.
 * Provides a method to load resources of the specified type.
 *
 * @tparam T The generic type of resources to be loaded.
 */
trait ResourceLoader[T] {

    def load(f: File): Try[T]
}
