# 📊 JGraphix – Java Graph Library

![Java](https://img.shields.io/badge/Java-17+-blue.svg) 
![Build](https://img.shields.io/badge/build-passing-brightgreen.svg) 
![License](https://img.shields.io/badge/license-MIT-lightgrey.svg) 
![Release](https://img.shields.io/github/v/release/Hardikgarg987/JGraphix?style=flat-square)

> A clean, extensible, and modular Java library for creating and working with graphs, featuring key algorithms like BFS, DFS, Dijkstra, Prim’s MST, Cycle Detection, and Topological Sort.

---

## 🎯 Why JGraphix?

Unlike bulky libraries or ad-hoc implementations, **JGraphix** is built with:

- 🧩 **Modularity** – Use only what you need  
- 🧪 **Test Coverage** – Robust JUnit-based unit tests included  
- 📚 **Simplicity** – Beginner-friendly code and structure  
- 🧠 **Classic Algorithms** – Implementations of popular graph algorithms  
- 🛠️ **Extensibility** – Add your own graph algorithms with ease  

---

## 🚀 Features

- ✅ Create **directed** and **undirected** graphs  
- 🏋️ Supports **weighted edges**  
- 🔍 Traverse graphs with **BFS** and **DFS**  
- 🔁 Detect **cycles** in directed & undirected graphs  
- 🌐 Compute **shortest paths** with **Dijkstra's algorithm**  
- 🌲 Generate **Minimum Spanning Tree** using **Prim’s algorithm**  
- 🧮 Perform **Topological Sort** for DAGs  
- 📦 **Modular**, **well-documented**, and **tested**  

---

## 📥 Installation

> Requires **Java 17** or higher.

1. **Clone the repository**

```bash
git clone https://github.com/Hardikgarg987/JGraphix.git
cd JGraphix
```

2. **Compile the source code**

```bash
javac -d out src/core/*.java src/algorithms/*.java
```

3. **(Optional) Run tests**  
Make sure `junit-platform-console-standalone.jar` is in the `lib/` folder.

**On Windows:**
```bash
java -cp "lib/junit-platform-console-standalone.jar;out" org.junit.platform.console.ConsoleLauncher --scan-classpath
```

**On Unix/macOS:**
```bash
java -cp "lib/junit-platform-console-standalone.jar:out" org.junit.platform.console.ConsoleLauncher --scan-classpath
```

---

## 🧪 Usage Example

Create a simple undirected graph and perform BFS traversal:

```java
import core.SimpleGraph;
import algorithms.BFS;

public class Main {
    public static void main(String[] args) {
        SimpleGraph graph = new SimpleGraph(false);  // false = undirected
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");

        BFS bfs = new BFS();
        System.out.println(bfs.traverse(graph, "A"));  // Output: [A, B, C, D]
    }
}
```

---

## 📁 Project Structure

```
JGraphix/
├── src/
│   ├── core/          # Graph interface, SimpleGraph, Edge class
│   └── algorithms/    # BFS, DFS, Dijkstra, PrimMST, Cycle Detection, Topological Sort
├── test/              # JUnit test classes
├── lib/               # External JARs (e.g., JUnit)
├── README.md
└── LICENSE
```

---

## 💡 Future Improvements (TODO)

- ⚙️ Support for Kruskal's MST  
- 📉 Graph visualization via JavaFX or Swing  
- 🌍 Export/Import from GraphML, JSON, or DOT format  
- 🧮 More algorithmic support (Bellman-Ford, Floyd-Warshall)  

---

## 🤝 Contributing

We welcome all contributions! To contribute:

- Fork the repository  
- Create a new branch: `git checkout -b feature/my-feature`  
- Make changes and commit: `git commit -am 'Add new feature'`  
- Push the branch: `git push origin feature/my-feature`  
- Open a Pull Request!

Please ensure your code is clean and covered by tests.

---

## 👤 Author

**Hardik Garg**  
📧 hardikgarg987@gmail.com  
🐙 GitHub: [https://github.com/Hardikgarg987](https://github.com/Hardikgarg987)
