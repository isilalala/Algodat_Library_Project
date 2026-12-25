# Algodat_Library_Project# ALGODAT API Library (`algoapi`)

Library Java yang berisi kumpulan implementasi struktur data dan algoritma inti untuk kebutuhan **Final Project Mata Kuliah Algoritma dan Struktur Data**, lengkap dengan wrapper API (`LibraryApiService`) dan program demo (`Main`).

## Daftar Isi
- [Fitur & Struktur Data](#fitur--struktur-data)
- [Struktur Direktori](#struktur-direktori)
- [Cara Compile & Menjalankan](#cara-compile--menjalankan)
- [Dokumentasi API (`LibraryApiService`)](#dokumentasi-api-libraryapiservice)
- [Aplikasi Stack & Queue (`Aplikasi`)](#aplikasi-stack--queue-aplikasi)
- [Contoh Output](#contoh-output)

## Fitur & Struktur Data
| Kategori | Class | Deskripsi |
| :--- | :--- | :--- |
| **Linked List** | `Node`, `MyList` | Single linked list dasar dengan operasi tambah, cek kosong, hitung ukuran, dan konversi ke `List`. |
| **Stack** | `Stack` | Struktur data LIFO berbasis linked list (`push`, `pop`, `top`, `isEmpty`). |
| **Queue** | `Queue` | Struktur data FIFO berbasis linked list (`add`, `remove`, `getFront`, `isEmpty`). |
| **Aplikasi** | `Aplikasi` | Pengecekan kurung seimbang, konversi infix ke postfix, evaluasi postfix, dan pengecekan palindrom. |
| **Sorting** | `Sorter`, `ArraySorter` | Bubble, Selection, Insertion, Shell Sort (berbasis `MyList`) serta Merge dan Quick Sort (berbasis array). |
| **Tree** | `TreeNode`, `BinarySearchTree` | Binary Search Tree dengan `insert`, `search`, dan traversal (`preorder`, `inorder`, `postorder`, `levelOrder`). |
| **Graph** | `Graph` | Representasi adjacency list (directed/undirected) dengan traversal `bfs` dan `dfs`. |
| **API Wrapper** | `LibraryApiService` | Pintu masuk terpadu yang mengembalikan hasil operasi dalam format `Map<String, Object>`. |

## Struktur Direktori
```text
algo-library-api/
├── .gitignore
├── README.md
└── src/
    └── main/
        └── java/
            └── algoapi/
                ├── lib/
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
                └── demo/
                    └── Main.java
