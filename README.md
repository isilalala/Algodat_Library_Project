# Algodat API Library

A Java library of core data structures and algorithms, built as the final project for the Algorithms and Data Structures course. It includes an API wrapper (`LibraryApiService`) and a demo program (`Main`).

## Features

| Category | Classes | Description |
| :--- | :--- | :--- |
| Linked List | `Node`, `MyList` | Singly linked list: add, size, empty check, convert to `List` |
| Stack | `Stack` | LIFO: `push`, `pop`, `top`, `isEmpty` |
| Queue | `Queue` | FIFO: `add`, `remove`, `getFront`, `isEmpty` |
| Applications | `Aplikasi` | Bracket checking, infix to postfix, postfix evaluation, palindrome check |
| Sorting | `Sorter`, `ArraySorter` | Bubble, Selection, Insertion, Shell (linked list); Merge, Quick (array) |
| Tree | `TreeNode`, `BinarySearchTree` | Insert, search, preorder, inorder, postorder, level order |
| Graph | `Graph` | Directed or undirected adjacency list with BFS and DFS |
| ADT Interfaces | `ListADT`, `StackADT`, `QueueADT` | Contracts for `MyList`, `Stack`, `Queue` |
| Testing | `TestRunner` | 47 test cases |
| API Wrapper | `LibraryApiService` | Returns results as `Map<String, Object>` |

## Project Structure

```text
.
├── README.md
└── src/main/java/algoapi/
    ├── lib/
    │   ├── ListADT.java
    │   ├── StackADT.java
    │   ├── QueueADT.java
    │   ├── Node.java
    │   ├── MyList.java
    │   ├── Stack.java
    │   ├── Queue.java
    │   ├── Aplikasi.java
    │   ├── Sorter.java
    │   ├── ArraySorter.java
    │   ├── TreeNode.java
    │   ├── BinarySearchTree.java
    │   ├── Graph.java
    │   └── LibraryApiService.java
    ├── demo/
    │   └── Main.java
    └── TestRunner.java
```

## Build and Run

Requires JDK 16 or later. Run from the project root (Git Bash, Linux, or macOS):

```bash
javac -d out src/main/java/algoapi/lib/*.java src/main/java/algoapi/demo/*.java
java -cp out algoapi.demo.Main
```

## Testing

```bash
javac -d out $(find src -name '*.java')
java -cp out algoapi.TestRunner
```

On Windows PowerShell, compile with:

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

Result: 47 passed, 0 failed.

## API Documentation (`LibraryApiService`)

```java
LibraryApiService api = new LibraryApiService();
```

| Method | Parameters | Returned keys |
| :--- | :--- | :--- |
| `runLinkedListOp(op, initial, value)` | `op`: `"add"` | `structure`, `size`, `isEmpty`, `elements` |
| `runStackOp(op, initial, value)` | `op`: `"push"` or `"pop"` | `structure`, `popped`, `top`, `elementsTopToBottom` |
| `runQueueOp(op, initial, value)` | `op`: `"enqueue"` or `"dequeue"` | `structure`, `removed`, `front`, `elementsFrontToBack` |
| `runSortOp(algorithm, data)` | `bubble`, `selection`, `insertion`, `shell`, `merge`, `quick` | `structure`, `algorithm`, `result` |
| `runTreeOp(values, searchTarget)` | values to insert, value to search | `structure`, `found`, `preorder`, `inorder`, `postorder`, `levelOrder` |
| `runGraphOp(directed, edges, start)` | direction flag, edge pairs, start vertex | `structure`, `directed`, `adjacencyList`, `bfs`, `dfs` |

### Examples

```java
api.runStackOp("pop", List.of("A", "B", "C"), null);
// {structure=stack, popped=C, top=B, elementsTopToBottom=[B, A]}

api.runSortOp("bubble", new int[]{5, 3, 8, 1, 2});
// {structure=sort, algorithm=bubble, result=[1, 2, 3, 5, 8]}
```

`runSortOp` does not modify the original array. An unknown algorithm name throws `IllegalArgumentException`. Bubble, selection, insertion, and shell sort also print their steps.

## Stack and Queue Applications (`Aplikasi`)

| Method | Example | Result |
| :--- | :--- | :--- |
| `cekKurung` | `"((a+b)"` | `false` |
| `infixKePostfix` | `"6 - (2 + 3) * 3"` | `6 2 3 + 3 * -` |
| `hitungPostfix` | `"6 2 3 + - 3 8 2 / + *"` | `7` |
| `cekPalindrom` | `"kasur rusak"` | `true` |

`infixKePostfix` supports single-character operands only.
