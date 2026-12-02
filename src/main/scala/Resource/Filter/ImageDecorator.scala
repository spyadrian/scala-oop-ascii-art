package Resource.Filter

import Resource.Image

/**
 * Represents an ImageDecorator used for decorating Image instances.
 * Using the decorator design pattern.
 *
 * @param src The source Image to be decorated.
 */
class ImageDecorator(src: Image) extends Image(src.data) {
    protected val _wrappee: Image = src
}
