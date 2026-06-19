# JavaCP - Java Competitive Programming Template

![Java](https://img.shields.io/badge/Java-21-orange)
![License](https://img.shields.io/badge/License-MIT-green)

A lightweight, efficient Java template project for competitive programming. This repository provides a reusable foundation with commonly-used algorithms, data structures, and fast I/O utilities optimized for Codeforces and other online judges.

## 📋 Table of Contents

- [Overview](#overview)
- [Project Structure](#project-structure)
- [Features](#features)
- [Getting Started](#getting-started)
- [Core Components](#core-components)
- [Algorithms & Utilities](#algorithms--utilities)
- [Usage Example](#usage-example)
- [Key Files](#key-files)

## 🎯 Overview

**JavaCP** is a competitive programming template designed to accelerate problem-solving in Java. It includes:

- Fast input/output handling via `FastScanner` and `StringBuilder`
- Pre-implemented common algorithms (GCD, LCM, modular exponentiation, binary search)
- Grid movement direction arrays for graph traversal
- Competitive programming constants (MOD, INF, LINF)
- JDK 21 compatibility

This template is ideal for:
- Codeforces contests
- Other online judge platforms
- Algorithm practice and learning
- Rapid prototyping of competitive programming solutions

## 📁 Project Structure

```
JavaCP/
├── src/
│   └── Templates/
│       └── Main.java              # Main template class with utilities
├── .idea/                          # IntelliJ IDEA configuration
│   ├── misc.xml                    # Project JDK configuration (Java 21)
│   ├── JavaCP.iml                  # Module configuration
│   ├── modules.xml                 # Module mapping
│   ├── vcs.xml                     # Git configuration
│   ├── .gitignore                  # IDE ignore rules
│   └── khelper-problems.xml        # Codeforces problem metadata
├── out/                            # Compiled output (build artifacts)
└── README.md                       # This file
```

## ✨ Features

### 1. **Fast Input/Output**
- `FastScanner`: Optimized buffered reader with tokenization
- `StringBuilder`: Efficient output accumulation
- Reduces I/O overhead common in competitive programming

### 2. **Mathematical Utilities**
- **GCD**: Euclidean algorithm implementation
- **LCM**: Computed via GCD
- **Modular Exponentiation**: Fast exponentiation with modulo
- **MOD Constant**: Pre-defined with `10^9 + 7` (standard for CP)

### 3. **Search Algorithms**
- **Lower Bound**: Binary search for first element >= target
- **Upper Bound**: Binary search for first element > target

### 4. **Grid Utilities**
- **4-Direction Arrays**: `DX4`, `DY4` for cardinal directions
- **8-Direction Arrays**: `DX8`, `DY8` for including diagonals
- Useful for BFS/DFS on 2D grids

### 5. **Standard Constants**
- `MOD = 1,000,000,007` (modulo for large number operations)
- `INF = 10^9` (integer infinity)
- `LINF = 10^18` (long infinity)

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 21 or higher
- IntelliJ IDEA (recommended) or any Java IDE

### Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com/chikatlarakesh/JavaCP.git
   cd JavaCP
   ```

2. **Open in IntelliJ IDEA:**
   - File → Open → Select the JavaCP directory
   - IntelliJ will auto-detect the Java module

3. **Compile and Run:**
   ```bash
   javac src/Templates/Main.java
   java -cp src Templates.Main
   ```

## 🔧 Core Components

### Main Class (`Templates.Main`)

The central class containing all utilities and the problem-solving framework.

**Key Members:**
- `main(String[] args)`: Entry point with test case loop
- `solve()`: Main problem-solving logic (implement here)
- `FastScanner`: Nested static class for input handling
- Static utility methods: `gcd()`, `lcm()`, `modPow()`, `lowerBound()`, `upperBound()`
- Static direction arrays and constants

### FastScanner Class

Efficient input reader using `BufferedReader` and `StringTokenizer`.

**Methods:**
- `next()`: Read next token as String
- `nextInt()`: Read next token as int
- `nextLong()`: Read next token as long
- `nextIntArray(int n)`: Read n integers into array
- `nextLongArray(int n)`: Read n longs into array

**Example:**
```java
FastScanner in = new FastScanner();
int n = in.nextInt();
int[] arr = in.nextIntArray(n);
```

## 📚 Algorithms & Utilities

### GCD (Greatest Common Divisor)
```java
long gcd(long a, long b)
```
- **Algorithm**: Euclidean algorithm
- **Time Complexity**: O(log(min(a, b)))
- **Use**: Find GCD of two numbers

### LCM (Least Common Multiple)
```java
long lcm(long a, long b)
```
- **Formula**: `(a / gcd(a, b)) * b`
- **Time Complexity**: O(log(min(a, b)))
- **Use**: Find LCM of two numbers

### Modular Exponentiation
```java
long modPow(long base, long exp)
```
- **Algorithm**: Binary exponentiation
- **Time Complexity**: O(log(exp))
- **Modulo**: `10^9 + 7` (can be customized)
- **Use**: Compute `base^exp % MOD` efficiently

### Binary Search - Lower Bound
```java
int lowerBound(int[] arr, int target)
```
- **Returns**: Index of first element >= target
- **Precondition**: arr must be sorted
- **Time Complexity**: O(log(n))

### Binary Search - Upper Bound
```java
int upperBound(int[] arr, int target)
```
- **Returns**: Index of first element > target
- **Precondition**: arr must be sorted
- **Time Complexity**: O(log(n))

### Direction Arrays

**4-Direction (Cardinal):**
```java
DX4 = {-1,  0,  1,  0}  // Up, Right, Down, Left
DY4 = { 0,  1,  0, -1}
```

**8-Direction (Cardinal + Diagonal):**
```java
DX8 = {-1, -1, -1,  0,  0,  1,  1,  1}
DY8 = {-1,  0,  1, -1,  1, -1,  0,  1}
```

## 💡 Usage Example

### Template Adaptation for a Problem

```java
static void solve() {
    // Read input
    int n = in.nextInt();
    int[] arr = in.nextIntArray(n);
    
    // Solve logic
    long result = 0;
    for (int x : arr) {
        result += x;
    }
    
    // Output
    out.append(result).append('\n');
}
```

### Multi-Test Case Setup

Uncomment this line in `main()`:
```java
// Uncomment if the problem has multiple test cases.
t = in.nextInt();
```

### Using Math Utilities

```java
static void solve() {
    long a = 12, b = 18;
    out.append("GCD: ").append(gcd(a, b)).append('\n');      // Output: GCD: 6
    out.append("LCM: ").append(lcm(a, b)).append('\n');      // Output: LCM: 36
    out.append("2^10 mod MOD: ").append(modPow(2, 10)).append('\n');
}
```

### Grid Traversal Example

```java
static void solve() {
    int n = in.nextInt(), m = in.nextInt();
    boolean[][] visited = new boolean[n][m];
    
    // BFS with 4-directions
    Queue<int[]> q = new LinkedList<>();
    q.add(new int[]{0, 0});
    visited[0][0] = true;
    
    while (!q.isEmpty()) {
        int[] curr = q.poll();
        int x = curr[0], y = curr[1];
        
        for (int i = 0; i < 4; i++) {
            int nx = x + DX4[i];
            int ny = y + DY4[i];
            if (nx >= 0 && nx < n && ny >= 0 && ny < m && !visited[nx][ny]) {
                visited[nx][ny] = true;
                q.add(new int[]{nx, ny});
            }
        }
    }
}
```

## 📄 Key Files

### Main.java
- **Location**: `src/Templates/Main.java`
- **Size**: 140 lines
- **Purpose**: Complete competitive programming template
- **Key Sections**:
  - Lines 1-4: Package and imports
  - Lines 6-19: Constants and static fields
  - Lines 21-34: Main method with test loop
  - Lines 36-51: Example solve() and utility methods
  - Lines 53-96: Advanced algorithms (modPow, bounds)
  - Lines 98-139: FastScanner implementation

### Configuration Files
- **misc.xml**: Java 21 JDK configuration
- **JavaCP.iml**: IntelliJ module setup
- **khelper-problems.xml**: Codeforces integration metadata (example: H. Slime and Queries)

## 🛠️ Customization

### Changing MOD
```java
static final int MOD = 998_244_353;  // Change as needed
```

### Adding Custom Constants
```java
static final int MAXN = 1_000_000;
static final double EPS = 1e-9;
```

### Extending with New Utilities
Add new utility methods to the `Main` class:
```java
static int digitSum(int n) {
    int sum = 0;
    while (n > 0) {
        sum += n % 10;
        n /= 10;
    }
    return sum;
}
```

## 🔍 IDE Integration

The project includes IntelliJ IDEA integration for **Codeforces**:
- KHelper plugin metadata for problem templates
- Pre-configured module structure
- Git version control ready

### Running with IDE
- **Build**: Ctrl+F9 (or Cmd+F9 on Mac)
- **Run**: Shift+F10 (or Ctrl+R on Mac)
- **Debug**: Shift+F9

## 📌 Notes

- This is a **template-based** project, not a framework
- Designed for single-file submission contests
- No external dependencies—uses only Java Standard Library
- All utilities are static for quick access
- Output is buffered for performance optimization

## 🤝 Contributing

Feel free to enhance this template! Suggested improvements:
- Additional search algorithms (ternary search, etc.)
- Graph algorithms (Dijkstra, DFS, etc.)
- Number theory utilities (prime sieve, modular inverse, etc.)
- Data structure implementations (segment trees, fenwick trees, etc.)

## 📝 License

This project is open source and available under the MIT License.

## 🙋 Author

Created by [chikatlarakesh](https://github.com/chikatlarakesh)

---

**Happy Coding! 🚀**

For questions or suggestions, feel free to open an issue or reach out!
