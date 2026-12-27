# Java package guide

[Home](README.md) · [Source directory](FOLDER_STRUCTURE_TREE.md) · [Progress](DSA_TRACKER.md)

Pick the package that describes the main technique in the implementation. For example, the grid in [Minimum XOR Path](src/dp/grid/MinimumXORPathInAGrid.java) stores reachable XOR states, while [Number of Closed Islands](src/graph/traversal/NumberOfClosedIslands.java) visits connected cells.

## Directory counts

A folder count includes all its descendants. The [detailed directory](FOLDER_STRUCTURE_TREE.md) lists the 76 directories that directly contain Java files.

| Folder | Files | Topics |
| --- | --- | --- |
| [_sandbox](src/_sandbox/) | 1 | Scratch program |
| [arrays](src/arrays/) | 57 | Array scans, sorting, prefix sums and matrices |
| [arrays101](src/arrays101/) | 24 | Introductory array drills |
| [binarysearch](src/binarysearch/) | 21 | Boundaries, rotated arrays and answer search |
| [bitmanipulation](src/bitmanipulation/) | 8 | XOR, masks and bit operations |
| [dp](src/dp/) | 50 | State transitions, games, grids and subsequences |
| [fenwicktree](src/fenwicktree/) | 1 | Prefix counts with point updates |
| [graph](src/graph/) | 70 | Traversal, connectivity, spanning trees and shortest paths |
| [hashing](src/hashing/) | 10 | Frequency maps and lookups |
| [heap](src/heap/) | 13 | Priority queues and order statistics |
| [interval](src/interval/) | 4 | Overlapping ranges and scheduling |
| [linkedlist](src/linkedlist/) | 20 | Node operations, reversal and cycle detection |
| [map](src/map/) | 1 | Hash map design |
| [math](src/math/) | 28 | Digits, geometry, combinatorics and games |
| [patterns](src/patterns/) | 3 | Pattern printing |
| [queue](src/queue/) | 10 | Queues and stack simulation |
| [recursion](src/recursion/) | 31 | Recursive decomposition and backtracking |
| [segmenttree](src/segmenttree/) | 4 | Range queries and updates |
| [set](src/set/) | 1 | Hash set design |
| [slidingwindow](src/slidingwindow/) | 15 | Fixed and variable windows |
| [sortalgorithms](src/sortalgorithms/) | 13 | Sorting and merge counting |
| [stack](src/stack/) | 14 | LIFO operations and monotonic stacks |
| [strings](src/strings/) | 51 | Parsing, character counts and parentheses |
| [tree](src/tree/) | 23 | Tree traversal and subtree properties |
| [trie](src/trie/) | 2 | Prefix lookup and word search |
| [twopointer](src/twopointer/) | 12 | Paired scans and fast and slow pointers |

## Package conventions

- Translate the path below `src/` to a dotted package name. For example, `src/dp/games/StoneGameIII.java` declares `package dp.games;`.
- Use `binarysearch.answer` when the search space consists of candidate answers. Use `binarysearch.rotated` for rotated arrays.
- Use `fenwicktree` for prefix updates and queries, `segmenttree` for interval aggregates, and `trie` for prefix lookup.
- Prefer the [shared list node](src/linkedlist/ListNode.java) when the required fields match. Recovered solutions with local node classes use their own package.
- Preserve alternate approaches in separate packages when they teach different techniques. Record one representative link per problem in the [index](LEETCODE_SOLUTIONS_INDEX.md).
- Keep class output outside `src/`. Follow the [build example](README.md#quick-start) from the repository root.

## Maintaining the inventory

After a move, check the [migration table](REORGANIZATION_SUMMARY.md), [recovery links](docs/recovered-java.md), [notes](DSA_NOTES.md) and [quick reference](QUICK_REFERENCE.md). Count tracked Java files with `git ls-files 'src/*.java' | wc -l`. A new implementation of an existing problem changes only the file count.
