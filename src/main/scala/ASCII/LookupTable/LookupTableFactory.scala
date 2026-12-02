package ASCII.LookupTable

import scala.util.Try

/**
 * Factory object responsible for creating instances of LookupTable.
 * It provides methods to generate various types of LookupTable instances.
 * Using the Factory design pattern.
 */
object LookupTableFactory {

    def getLookupTable(name: String, characters: String): Try[LookupTable] = Try {

        name.toLowerCase match {
            case "bourkes" => new BourkesLookupTable
            case "spycher" => new SpycherLookupTable
            case "custom" =>
                if (characters.isEmpty)
                    throw new IllegalArgumentException("No characters were provided for the custom table.")
                new CustomLookupTable(characters)

            case _ => throw new UnsupportedOperationException("The lookup table is not supported.")
        }
    }

}
