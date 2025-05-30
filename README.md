
# JGraphix — Java Graph Library

A modular, easy-to-use Java library for creating and working with graphs.  
Supports common graph algorithms like BFS, DFS, Dijkstra, Prim’s MST, Cycle Detection, and Topological Sort.  
Designed with simplicity, extensibility, and clear APIs in mind.

---

## Features

- Create directed and undirected graphs with weighted edges  
- Perform Breadth-First Search (BFS) and Depth-First Search (DFS) traversals  
- Detect cycles in directed and undirected graphs  
- Compute shortest paths using Dijkstra’s algorithm  
- Generate Minimum Spanning Trees with Prim’s algorithm  
- Perform Topological Sorting of Directed Acyclic Graphs (DAGs)  
- Clean, documented, and tested codebase

---

## Installation

1. **Clone the repository:**  
   ```bash
   git clone https://github.com/your-username/JGraphix.git
   cd JGraphix
   ```

2. **Compile the source code:**  
   ```bash
   javac -d out src/core/*.java src/algorithms/*.java
   ```

3. **(Optional) Run tests:**  
   If you have JUnit jar downloaded, you can run tests with:  
   ```bash
   java -cp "path-to-junit.jar;out" org.junit.platform.console.ConsoleLauncher --scan-classpath
   ```

---

## Usage

Example of creating a simple graph and running BFS traversal:

```java
import core.SimpleGraph;
import algorithms.BFS;

public class Main {
    public static void main(String[] args) {
        SimpleGraph graph = new SimpleGraph(false);  // undirected graph
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");

        BFS bfs = new BFS();
        System.out.println(bfs.traverse(graph, "A"));  // Output: [A, B, C, D]
    }
}
```

---

## Project Structure

```
JGraphix/
├── src/
│   ├── core/          # Graph interface, SimpleGraph implementation, Edge class
│   ├── algorithms/    # BFS, DFS, Dijkstra, PrimMST, Cycle Detection, Topological Sort
├── tests/             # JUnit test classes for algorithms and core components
├── README.md          # This documentation
└── lib/               # External libraries (e.g., JUnit jars)
```

---

## Contributing

Contributions are welcome! Please:

- Fork the repository  
- Create your feature branch (`git checkout -b feature/MyFeature`)  
- Commit your changes (`git commit -am 'Add some feature'`)  
- Push to the branch (`git push origin feature/MyFeature`)  
- Open a Pull Request  

---

## License

This project is licensed under the MIT License. See the LICENSE file for details.

---

## Contact

Created by Hardik Garg — hardikgarg987@gmail.com
GitHub: [https://github.com/Hardikgarg987](https://github.com/Hardikgarg987)
