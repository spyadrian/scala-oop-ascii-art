# Scala OOP ASCII Art

An image-to-ASCII-art command-line tool in **Scala**, designed around **object-oriented principles** and classic **GoF design patterns** (**Decorator**, **Command**, **Strategy**), with **76 ScalaTest unit tests**.

The BI-OOP course was based on *Programming in Scala* (Odersky, Spoon & Venners), *Effective Java* (Joshua Bloch) and *Design Patterns: Elements of Reusable Object-Oriented Software* (Gamma, Helm, Johnson & Vlissides, the "Gang of Four").

> Czech Technical University in Prague (FIT) · BI-OOP Object-Oriented Programming · Exchange semester, Fall 2023 · Solo project

<p align="center"><img src="docs/demo.gif" width="760" alt="Terminal demo: a photo of an analog clock converted three times — with the Spycher table, then mirrored (the numbers appear reversed), then inverted and rendered with a custom four-character table"></p>

## Overview

The program loads an image (or generates a random one), applies a chain of filters, converts every pixel to a character through a lookup table, and prints the result or writes it to a file:

```
input  ──►  filters  ──►  ASCII conversion  ──►  output
--image       --invert      --table bourkes        --output-console
--image-random --flip x|y   --table spycher        --output-file <path>
              --brightness  --custom-table <chars>
```

Each command-line option becomes a **command object**. The commands are sorted by stage, then executed one after the other. Filters run in the order they were given.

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
├── docs/                         demo GIF and its input image
└── .github/workflows/ci.yml      tests + coverage on GitHub Actions
```

## Tech

Scala 2.13 · sbt · ScalaTest · scoverage · OOP · GoF design patterns · Java ImageIO

## Credits & license

Released under the [MIT license](LICENSE).
The 70-character ramp of the Bourke table comes from [Paul Bourke's character representation of grey scale images](https://paulbourke.net/dataformats/asciiart/).
Demo photo by [petradr](https://unsplash.com/photos/8hgm6mKK04U) on Unsplash (via [Lorem Picsum](https://picsum.photos)), under the [Unsplash License](https://unsplash.com/license); resized to 90 × 30 for the demo.
