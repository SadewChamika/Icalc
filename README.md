# Icalc - Number Converter

A console-based number converter written in Java. Convert numbers between decimal, binary, octal, and hexadecimal, or translate between decimal and Roman numerals, all from a simple menu.

## Features

- **Decimal, Binary, Octal, and Hexadecimal converters**: enter a number in one base and see it in the other three
- **Roman numeral converter**: decimal to Roman and Roman to decimal (supports 1 - 3999)
- **Input validation**: rejects invalid digits for the chosen base and incorrectly written Roman numerals (e.g. `IIV`)
- **Simple menu**: type `1` or `01` to pick an option
- **Works on Windows, macOS, and Linux**

## Requirements

- Java 11 or newer (JDK)

## How to Run

1. Clone the repository:
   ```
   git clone https://github.com/SadewChamika/Icalc.git
   cd Icalc
   ```
2. Compile:
   ```
   javac Icalc.java
   ```
3. Run:
   ```
   java Icalc
   ```

## Usage

On the home page, pick an option:

```
[01] Decimal Converter
[02] Binary Converter
[03] Octal Converter
[04] Hexadecimal Converter
[05] Roman Number Converter
```

### Example: Decimal Converter

```
Enter a Decimal number: 255

        Binary number: 11111111
        Octal number: 377
        Hexadecimal number: FF
```

### Example: Decimal to Roman

```
Enter a Decimal number: 1994

        Roman numeral: MCMXCIV
```

### Example: Roman to Decimal

```
Enter a Roman number: MCMXCIV

        Decimal number: 1994
```

## How It Works

- Base conversions use repeated division (`n % base` and `n / base`) and a lookup array of digits (`0-9`, `A-F`).
- Decimal to Roman walks down a table of values (1000, 900, 500, ... 1) and appends the matching symbols.
- Roman to decimal reads the letters from right to left, subtracting a value when a smaller letter comes before a larger one. The result is converted back to Roman and compared with the original input to reject invalid numerals.

## Limitations

- Only non-negative whole numbers are supported.
- Input is limited to 15 digits.
- Roman numerals are limited to 1 - 3999.

## Project Structure

```
.
├── Icalc.java
├── README.md
└── .gitignore
```

