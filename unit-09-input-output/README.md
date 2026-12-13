# Unit 9: Input and Output

**Author:** sandeeprsuthar

**Syllabus topics:** I/O classes, file management with the File class, byte streams, character streams, text input/output, binary input/output, random access file operations (plus java.nio.file).

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> Sample input files are in `data/`. Programs write their results to an `output/` folder. **Run with the working directory set to this unit folder** (see the IDE steps).

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_FileClass](src/unit09/P01_FileClass.java) | File management with java.io.File |  |
| [P02_ByteStreams](src/unit09/P02_ByteStreams.java) | Byte streams: read/write raw bytes (images, PDFs, any file) |  |
| [P03_CharacterStreams](src/unit09/P03_CharacterStreams.java) | Character streams: read/write TEXT as characters (16-bit Unicode), not raw bytes |  |
| [P04_TextIOPrintWriterScanner](src/unit09/P04_TextIOPrintWriterScanner.java) | Text input/output with PrintWriter (write formatted text) and Scanner (read and parse text) |  |
| [P05_BinaryDataStreams](src/unit09/P05_BinaryDataStreams.java) | Binary input/output with DataOutputStream / DataInputStream |  |
| [P06_ObjectSerialization](src/unit09/P06_ObjectSerialization.java) | Object serialization: save whole objects to a file (ObjectOutputStream) and load them back (ObjectInputStream) |  |
| [P07_RandomAccessFile](src/unit09/P07_RandomAccessFile.java) | Random access file operations: jump to any position with seek() and read or write there, without reading the whole file |  |
| [P08_NioFiles](src/unit09/P08_NioFiles.java) | Extra: the modern file API java.nio.file (Java 7/8): Path, Paths and the Files helper class |  |
| [P09_CsvStudentReport](src/unit09/P09_CsvStudentReport.java) | Read student marks from a CSV file, compute results, and write two output files: a formatted result report (TXT) and... | Real world |
| [P10_LogFileAnalyzer](src/unit09/P10_LogFileAnalyzer.java) | Analyse a server log file (data/app.log) like an operations engineer | Real world |
| [P11_FileEncryptAndBackup](src/unit09/P11_FileEncryptAndBackup.java) | Protect and back up files with streams | Real world |

## Run from the command line

From this folder (`unit-09-input-output`):

```bash
javac -d out src/unit09/*.java
java -cp out unit09.P01_FileClass
```

Single-file programs can also run directly (Java 11+): `java src/unit09/P01_FileClass.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
