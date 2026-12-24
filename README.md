# Huffman compressor

Makes files smaller with Huffman coding, and restores them exactly. Written in Java.

Normally Huffman coding gives a short code to each common byte. Here you can also choose to code 2, 3 or more bytes at a time. Bigger groups can compress better, but the file has to store a longer code list:

| File | Original | 1 byte | 2 bytes | 3 bytes |
|---|---|---|---|---|
| Table of numbers (CSV) | 36,840 bytes | 54% | **44%** | 46% |
| Source code and notes | 237,620 bytes | 65% | **62%** | 73% |
| Short report | 28,797 bytes | **71%** | 83% | 118% |

The percentages are the compressed size compared with the original. For the short report, 3 bytes at a time made the file bigger.

## Run it

You need Java 21 and Maven.

```bash
cd Huffman/Huffman
mvn package
java -cp target/Huffman-1.0-SNAPSHOT.jar com.backend.Main c notes.txt 2
java -cp target/Huffman-1.0-SNAPSHOT.jar com.backend.Main d 2.notes.txt.hc
```

`c` compresses, and the number is how many bytes to group. `d` restores the file.

## Also here

`Weighted Activity Selection` picks the most valuable set of activities that don't overlap in time.
