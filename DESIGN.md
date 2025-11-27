## Design Decisions

### Current Implementation Approach

**1. Frequency Array vs String Sorting**
  - **Performance**: O(n) time complexity for frequency counting vs O(m log m) for string sorting (where m is word length)
  - **Memory**: Fixed 26*4 = 104 bytes per word vs variable character array
  - **Maintainability**: Clear intent and easy to understand letter counting logic

**2. Custom Comparison Method**
  - **Efficiency**: Early termination on first mismatched letter frequency
  - **Flexibility**: Can be used both for equality checking and ordering
  - **Performance**: Avoids creating new string objects for comparison

**3. In-Memory Processing**
  - **Simplicity**: Straightforward implementation for moderate dataset sizes
  - **Performance**: Single pass through data with efficient sorting
  - **Maintainability**: Clear data flow and easy debugging

**4. Pure Java Implementation**
  - **Dependency Management**: Zero external dependencies
  - **Portability**: Runs on any system with JVM
  - **Learning Value**: Demonstrates fundamental algorithms

## Scalability Considerations

### Current Limitations
- **Memory**: Entire dataset loaded into RAM
- **Single-threaded**: No parallel processing
- **File I/O**: Sequential reading without streaming

The solution performs rather well on 10 million dataset, but bigger ones require some changes.

#### Required Changes for Scaling to 100 Billion Words:

- **Stream Processing**: Read file in chunks rather than loading entirely
- **HashMap Grouping**: Use frequency pattern as key to group anagrams
- **Efficient Data Structures**: Use primitive collections or custom objects