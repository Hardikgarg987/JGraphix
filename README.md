# 📊 JGraphix – Java Graph Library

**Try the example with Java 17.** Download [jgraphix-1.1.0.jar](https://github.com/Hardikgarg987/JGraphix/releases/download/v1.1.0/jgraphix-1.1.0.jar) from the [public release](https://github.com/Hardikgarg987/JGraphix/releases/tag/v1.1.0), then run `java -jar jgraphix-1.1.0.jar`. The six-node example prints the selected edges and a total weight of 14.

Version 1.1.0 returns an empty tree for empty and singleton graphs. Prim’s algorithm now rejects directed and disconnected input instead of presenting a partial result as a spanning tree.


![Java](https://img.shields.io/badge/Java-17+-blue.svg) 
[![Java tests](https://github.com/Hardikgarg987/JGraphix/actions/workflows/tests.yml/badge.svg)](https://github.com/Hardikgarg987/JGraphix/actions/workflows/tests.yml)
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

2. **Compile and test with JDK 17 and Maven 3.8+**

```sh
mvn clean verify
java -cp target/classes Main
```

The build includes both `src` and `test` and fails if no tests run. The example prints a minimum spanning tree with total weight 14. The library JAR is written to `target/`.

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
├── pom.xml            # Java 17 and JUnit Jupiter
├── README.md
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

## Migrating from hGraph

[The original hGraph project](https://github.com/Hardikgarg987/hGraph) is archived.
Use `core.IndexedGraph` for fixed integer vertices. This example uses six vertices so index 5 is valid.

```java
var graph = new core.IndexedGraph(6, false);
graph.addEdge(0, 4, 5);
graph.addEdge(4, 5, 2);
System.out.println(graph.bfs(0));  // [0, 4, 5]
System.out.println(graph.dijkstra(0)[5]);  // 7
```

Use dfs(start), getList() and getMatrix() for traversal and snapshots.
Repeated edges replace the weight. Use weights from 0 through Integer.MAX_VALUE - 1.
Integer.MAX_VALUE marks missing edges or out-of-range distances. Build a matrix only
for small graphs. The archived project retains the original printing overloads.
