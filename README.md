# Scala OOP ASCII Art

An image-to-ASCII-art command-line tool in **Scala**, designed around **object-oriented principles** and classic **GoF design patterns** (**Decorator**, **Command**, **Strategy**), with **76 ScalaTest unit tests**.

> Czech Technical University in Prague (FIT) · BI-OOP Object-Oriented Programming · Exchange semester, Fall 2023 · Solo project

## Overview

The program loads an image (or generates a random one), applies a chain of filters, converts every pixel to a character through a lookup table, and prints the result or writes it to a file:

```
input  ──►  filters  ──►  ASCII conversion  ──►  output
--image       --invert      --table bourkes        --output-console
--image-random --flip x|y   --table spycher        --output-file <path>
              --brightness  --custom-table <chars>
```

Each command-line option becomes a **command object**. The commands are sorted by stage, then executed one after the other. Filters run in the order they were given.

## Course background

BI-OOP was built on three books. This is where each one shows in the code:

| Book | In this project |
|---|---|
| *Programming in Scala*, Odersky, Spoon & Venners | Traits as interfaces (`LookupTable`, `Resource`), generic traits (`ResourceLoader[T]`, `ASCIIConverter[T]`), singleton `object`s (`ImageLoader`, `LookupTableFactory`, `ASCIISaver`), pattern matching on argument pairs (`case Seq("--flip", axis)`) and on operation types, and error handling with `Try`. |
| *Effective Java*, Joshua Bloch | Static factory method (Item 1: `LookupTableFactory.getLookupTable`), defensive copies (Item 50: `Image.data` returns a copy of the pixel array), referring to objects by their interfaces (Item 64: the converter only knows the `LookupTable` trait), standard exceptions (Item 72: `IllegalArgumentException`, `UnsupportedOperationException`, `IndexOutOfBoundsException`, …). |
| *Design Patterns*, Gamma, Helm, Johnson & Vlissides (GoF) | **Decorator**, **Command** and **Strategy**, detailed below. |

## Design patterns

| Pattern | Where | How it is used |
|---|---|---|
| **Decorator** | `Resource/Filter/` | `ImageDecorator` is an `Image` that wraps another `Image`. `GreyscaleFilter`, `InvertFilter`, `FlipFilter` and `BrightnessFilter` override how pixels are read (`getARGB`, `data`). `InvertFilter` and `BrightnessFilter` themselves wrap a `GreyscaleFilter`. |
| **Command** | `UserInterface/Operation/` | Every option is an `Operation` with an `execute(): Try[Unit]` method. Four abstract subclasses give the stage priority: `InputOperation` (100), `FilterOperation` (200), `ASCIIOperation` (300), `OutputOperation` (400). `CommandLineParser` builds the commands and sorts them. `Main` reacts to a failure by its type: a failed input or conversion aborts the program, while a failed filter or output only prints a warning. |
| **Strategy** | `ASCII/LookupTable/` | `ImageToASCIIConverter` receives a `LookupTable` and delegates each grey level → character mapping to it: `BourkesLookupTable` (linear, 70 characters), `SpycherLookupTable` (non-linear, 8 characters with more detail in the mid-tones) or `CustomLookupTable` (user-given characters). |
| Simple factory | `LookupTableFactory` | Chooses the lookup table from its name, so the conversion operation does not depend on the concrete classes. |

```mermaid
classDiagram
    direction LR
    class Image {
        +data
        +getPixel(x, y) Try~Int~
        +getARGB(x, y)
    }
    Resource <|.. Image
    Image <|-- ImageDecorator
    ImageDecorator o-- Image : wraps
    ImageDecorator <|-- GreyscaleFilter
    ImageDecorator <|-- InvertFilter
    ImageDecorator <|-- FlipFilter
    ImageDecorator <|-- BrightnessFilter

    class Operation {
        <<abstract>>
        +priority Int
        +execute() Try~Unit~
    }
    Operation <|-- InputOperation
    Operation <|-- FilterOperation
    Operation <|-- ASCIIOperation
    Operation <|-- OutputOperation

    class LookupTable {
        <<trait>>
        +getChar(value) Try~Char~
    }
    LookupTable <|.. BourkesLookupTable
    LookupTable <|.. SpycherLookupTable
    LookupTable <|.. CustomLookupTable
    LookupTableFactory ..> LookupTable : creates
    ImageToASCIIConverter --> LookupTable : uses
```

## Usage

Requires a JDK (tested with Java 11) and [sbt](https://www.scala-sbt.org/).

```bash
sbt "run --image path/to/image.jpg --flip x --brightness 20 --table spycher --output-console"
```

Or build a standalone jar:

```bash
sbt assembly
java -jar target/scala-2.13/ASCIIArt-assembly-1.0.0.jar --image-random --invert --output-file out.txt
```

| Option | Effect |
|---|---|
| `--image <path>` / `--image-random` | Input: a `.jpg` or `.png` file, or a random image (exactly one is required) |
| `--invert`, `--flip <x\|y>`, `--brightness <int>` | Filters, applied in the given order (they can be repeated) |
| `--table <bourkes\|spycher>` / `--custom-table <chars>` | Lookup table, from darkest to lightest character (default: `bourkes`) |
| `--output-console`, `--output-file <path>` | Outputs (both can be used at once) |

## Tests

```bash
sbt test                                   # 76 tests
sbt clean coverage test coverageReport     # coverage report in target/scala-2.13/scoverage-report/
```

The suite covers every filter, lookup table, operation, the loader, the saver and the command-line parser, with **89 % statement** and **83 % branch** coverage (scoverage). GitHub Actions runs the tests and the coverage report on every push.

The first commit is the project as it was submitted. The following commits only make the test suite run with sbt outside of Windows/IntelliJ and fix an ignored bounds check.

## Repository structure

```
├── src/main/scala/
│   ├── Main.scala                runs the sorted commands, handles failures
│   ├── Resource/                 Image, loader, filters (Decorator)
│   ├── ASCII/                    converter, lookup tables (Strategy), saver
│   └── UserInterface/            command-line parser, operations (Command)
├── src/test/
│   ├── scala/                    ScalaTest suites, same layout as main
│   └── resources/                sample images
├── build.sbt, project/           sbt build (sbt-assembly, sbt-scoverage)
└── .github/workflows/ci.yml      tests + coverage on GitHub Actions
```

## Tech

Scala 2.13 · sbt · ScalaTest · scoverage · OOP · GoF design patterns · Java ImageIO

## Credits & license

Released under the [MIT license](LICENSE).
The 70-character ramp of the Bourke table comes from [Paul Bourke's character representation of grey scale images](https://paulbourke.net/dataformats/asciiart/).
