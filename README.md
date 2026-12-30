# OOP Practical 2 — JVM Compile/Run and Stack-Heap Memory Trace (AM25417406)

## Aim
Compile a Java program with `javac` and run it on the JVM, then build a small
multi-object program and trace the stack and heap memory used by each object.

## Compile and Run
```bat
javac MemoryTrace.java      # compiles to Student.class and MemoryTrace.class (bytecode)
java MemoryTrace            # JVM loads classes, verifies bytecode, executes main()
```
`javac` translates `.java` source into platform-independent `.class` bytecode.
The JVM's class loader loads the bytecode; the execution engine (interpreter/JIT)
runs it.

## Program
- `Student` objects are created with `new` (allocated on the heap).
- `s1` and `s3` reference the same heap object (alias); `s2` references a different one.
- `average(a,b)` creates a new stack frame; locals `a,b,result` exist only during the call.
- `s2 = null` removes the reference, making that Student object eligible for garbage collection.

## Stack vs Heap (trace)
| Area | What it stores | Lifetime |
|---|---|---|
| Stack | Method frames, local variables, object references, parameters | Created on call, removed on return (LIFO) |
| Heap | Objects created with `new` and their instance fields | Lives until unreachable, then GC may reclaim |
| Method area / Metaspace | Class metadata, bytecode, static members | For loaded classes |

The program prints the actual object identities (`System.identityHashCode`) proving
`s1==s3` and `s1!=s2`, then prints a conceptual stack/heap diagram.

## Files
- `MemoryTrace.java`, `output.txt`, `screenshots/`
