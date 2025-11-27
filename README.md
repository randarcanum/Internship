# Anagram Sorter

A simple Java application that reads words from a file, identifies anagrams, and groups them together in the output.

## Project Structure

* project/
	+-- src/
		+-- AnagramSorter.java
		+-- Word.java
    +-- res/
		+-- sample.txt
	+-- bin/

## Prerequisites

-   Java JDK 8 or higher\
-   A text file named `sample.txt` in the `res` directory containing words to process

## Building the Project

Compile the Java files:

``` bash
javac -d bin src/AnagramSorter.java src/Word.java
```

This will compile both Java files and place the class files in the `bin` directory.

## Running the Program

Execute from the project root directory:

``` bash
java -cp bin AnagramSorter
```

## Ensure Your Input File

-   Create a file named `sample.txt` in the `res` directory
-   Add one word per line in the file

Example `sample.txt` content:

``` text
act
cat
tree
race
care
acre
bee
```

## How It Works

-   The program reads words from `res/sample.txt`
-   It identifies anagrams (words with the same letters in different orders)
-   Groups anagrams together in the output, with each group on a separate line

Example output:

``` text
tree
bee
act cat
race care acre
```

## Notes

-   The program expects lowercase letters only in the input file\
-   Words are sorted and grouped based on their anagram relationships\
-   If the input file is not found, you'll see a "File not found" message