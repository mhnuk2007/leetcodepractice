# Java algorithms and LeetCode practice

Explore Java implementations by [problem number](LEETCODE_SOLUTIONS_INDEX.md), [algorithm](QUICK_REFERENCE.md) or [source folder](FOLDER_STRUCTURE_TREE.md). For interview preparation, start with the [30-day plan](#30-day-interview-roadmap) and [pattern notes](DSA_NOTES.md).

**Mohan Lal** · [GitHub](https://github.com/mhnuk2007) · [LeetCode](https://leetcode.com/u/mhnuk2007/) · [LinkedIn](https://www.linkedin.com/in/mhnuk2007/) · [Portfolio](https://mhnuk2007.tech/)

## Progress overview

| December 27, 2026 | Count | What it measures |
|---|---:|---|
| [LeetCode profile](DSA_TRACKER.md) | 350 | 129 easy, 168 medium and 53 hard across all languages |
| [Java source files](FOLDER_STRUCTURE_TREE.md) | 487 | Solutions, alternative implementations, exercises and helpers |
| [Top-level folders](DSA_REPOSITORY_STRUCTURE.md) | 26 | 76 directories contain Java files directly |
| [Recovered Java submissions](docs/recovered-java.md) | 131 | All 131 targeted problems, already included in the totals above |

The [problem index](LEETCODE_SOLUTIONS_INDEX.md) identifies 348 source matches, an incomplete entry for #1192 and a missing implementation for #3534. See the [plain-text inventory](solvedproblems.txt) for the full lists of IDs and files.

## Quick start

From the repository root, run these commands in Git Bash with JDK 21 or later. They compile the tracked Java sources and run a [binary search example](src/binarysearch/advanced/PeakIndexInMountainArray.java).

```bash
git ls-files 'src/*.java' > sources.txt
mkdir -p out
javac -encoding UTF-8 -proc:none -d out @sources.txt
java -cp out binarysearch.advanced.PeakIndexInMountainArray
```

The example prints `1`, `2`, `1` and `3` on separate lines. In IntelliJ IDEA, mark `src` as the Sources Root. Some solutions expose only the judge method. Call those methods from a test or a small driver.

## Project structure

Use the [package guide](DSA_REPOSITORY_STRUCTURE.md) for folder counts and conventions. The [migration table](REORGANIZATION_SUMMARY.md) maps 123 old paths to their replacements.

| Practice goal | Start here |
|---|---|
| Scan an array using two indices | [3Sum Closest](src/twopointer/ThreeSumClosest.java) |
| Search for a feasible answer | [Koko Eating Bananas](src/binarysearch/answer/KokoEatingBananas.java) |
| Compare graph techniques | [BFS](src/graph/traversal/NumberOfProvinces.java) and [union-find](src/graph/unionfind/CountTheNumberOfCompleteComponents.java) |
| Compare range data structures | [Fenwick tree](src/fenwicktree/DistributeElementsIntoTwoArraysII.java) and [segment tree](src/segmenttree/LongestSubstringOfOneRepeatingCharacter.java) |
| Learn dynamic programming | [Palindromes](src/dp/palindrome/), [grids](src/dp/grid/) and [games](src/dp/games/) |
| Explore search trees | [Backtracking](src/recursion/backtracking/) and [tries](src/trie/) |

## Study topics

Each row counts exercises in one [problem set](#problem-sets). A problem can appear under several topics. These counts also include unnumbered exercises. The separate graph concept checklist is excluded.

| Study topic | Checked | Exercises |
| --- | --- | --- |
| [Arrays & Two Pointers](#topic-1) | 55 | 55 |
| [Sliding Window](#topic-2) | 7 | 19 |
| [Strings](#topic-3) | 19 | 28 |
| [HashMap / HashSet](#topic-4) | 11 | 23 |
| [Binary Search](#topic-5) | 20 | 31 |
| [Linked List](#topic-6) | 14 | 26 |
| [Stack & Queue](#topic-7) | 12 | 31 |
| [Heap / Priority Queue](#topic-8) | 11 | 22 |
| [Trees](#topic-9) | 22 | 50 |
| [Backtracking](#topic-10) | 16 | 23 |
| [Graphs](#topic-11) | 21 | 29 |
| [Dynamic Programming](#topic-12) | 22 | 49 |
| [Greedy](#topic-13) | 3 | 14 |
| [Trie](#topic-14) | 2 | 5 |
| [System Design / LLD](#topic-15) | 0 | 3 |
| [Bit Manipulation](#topic-16) | 5 | 13 |
| [Daily Challenges](#topic-17) | 5 | 6 |

[Daily log](#daily-log) · [Multi-pattern index](#multi-pattern-index) · [Contributing](#contributing)

## 30-day interview roadmap

### Revision buckets

| Bucket | Re-solve after | Purpose                              |
|--------|----------------|--------------------------------------|
| Day+1  | Next day       | Confirms initial understanding       |
| Day+3  | 3 days later   | Short-term retention check           |
| Day+7  | 1 week later   | Pattern solidification               |
| Day+21 | 3 weeks later  | Long-term retention before interview |

---

### Phase 1 — Core Interview Patterns (Days 1–10)

> **Checkpoint goal:** Tree / BST / Heap / Graph basics feel structured, not random.

| Day    | Problems                             | Focus                                                  |
|--------|--------------------------------------|--------------------------------------------------------|
| Day 1  | 110 · 543 · 104 (re-solve)           | Height-based recursion · returning values cleanly      |
| Day 2  | 98 (re-solve) · 700 (re-solve) · 235 | BST rules · search space pruning                       |
| Day 3  | 236 · 112 · 113                      | DFS + backtracking on trees                            |
| Day 4  | 215 · 1046 · PriorityQueue drill     | Min heap vs max heap · Java comparator fluency         |
| Day 5  | 347 · 703 · 295 (stretch)            | Top-K pattern · stream heap · two-heaps pattern        |
| Day 6  | 200 · 695                            | DFS on grids · visited thinking                        |
| Day 7  | 994 · 1091                           | Multi-source BFS · shortest path on grids              |
| Day 8  | 207 · 210                            | Topological sort · course schedule pattern             |
| Day 9  | 424 · 567                            | Variable sliding window · frequency map                |
| Day 10 | 438 · 1004                           | Expand/shrink discipline · review weak window mistakes |

---

### Phase 2 — Backtracking + DP (Days 11–20)

> **Checkpoint goal:** Write subsets, combination sum, and core 1D DP patterns from memory.

| Day    | Problems                             | Focus                                           |
|--------|--------------------------------------|-------------------------------------------------|
| Day 11 | 22 (re-solve) · 78 (re-solve)        | Backtracking template · choose → explore → undo |
| Day 12 | 39 (re-solve) · 40                   | Reuse vs no-reuse branches                      |
| Day 13 | 79 (re-solve) · 131 (re-solve)       | Grid backtracking · path partitioning           |
| Day 14 | 70 (re-solve) · 198                  | 1D DP basics · state definition                 |
| Day 15 | 213 · 53                             | Circular DP vs Kadane                           |
| Day 16 | 322 · 518                            | Unbounded knapsack intuition                    |
| Day 17 | 300 · LIS binary-search optimization | DP to optimized pattern jump                    |
| Day 18 | 1143                                 | 2D DP · subsequence thinking                    |
| Day 19 | 139                                  | Prefix / state transitions                      |
| Day 20 | DP review · re-solve 2 from memory   | Memoization → tabulation fluency                |

---

### Phase 3 — Interview Simulation (Days 21–30)

> **Checkpoint goal:** Explain BFS vs DFS, topological sort, two-heaps, sliding window, and DP transitions without notes.

| Day    | Problems                                 | Focus                             |
|--------|------------------------------------------|-----------------------------------|
| Day 21 | 200 · 215 · 347 · 295 (try)              | Graph + Heap mixed set            |
| Day 22 | 198 · 424 · 567 · 300 (try)              | DP + Sliding Window mixed set     |
| Day 23 | 98 · 39 (re-solve) · 79 · 131 (re-solve) | Tree + Backtracking mixed set     |
| Day 24 | 207 · 322 · 139 · 210                    | Graph + DP decision-making        |
| Day 25 | 703 · 110 · 438 · 994                    | Timed mixed practice              |
| Day 26 | 2 problems in 45 min                     | No help · no notes · review after |
| Day 27 | 2 new problems in 45 min                 | Same rules · different mix        |
| Day 28 | 1 hard problem for 45 min                | Deep review after timeout         |
| Day 29 | 3 problems from weakest category         | Weak-area attack only             |
| Day 30 | 1 Graph · 1 DP · 1 Tree · 1 Backtracking | Final memory re-solve day         |

---

## Daily Log

| Date   | Problems                                                                                             | Notes                                                                                                                                                                                                                             |
|--------|------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Dec 27 | 131 recovered Java submissions | [Recovery index](docs/recovered-java.md) and [package changes](REORGANIZATION_SUMMARY.md) |
| May 19 | 209, 2461, sliding window notes                                                                      | Minimum Size Subarray Sum · Maximum Sum of Distinct Subarrays With Length K · DynamicWindow and SlidingWindow practice/refactor                                                                                                   |
| May 4  | README updated                                                                                       | File count corrected to 281 (verified from directory tree); folder breakdowns updated                                                                                                                                             |
| May 3  | 106                                                                                                  | Construct Binary Tree from Inorder and Postorder Traversal                                                                                                                                                                        |
| May 3  | 796                                                                                                  | Rotating String                                                                                                                                                                                                                   |
| May 3  | 96, 95                                                                                               | Unique Binary Search Trees · Unique Binary Search Trees II                                                                                                                                                                        |
| May 3  | 236, 235, 112, 113                                                                                   | Lowest Common Ancestor of Binary Tree · Lowest Common Ancestor of BST · Path Sum · Path Sum II                                                                                                                                    |
| May 2  | 543                                                                                                  | Diameter of Binary Tree                                                                                                                                                                                                           |
| Apr 30 | 322, 518                                                                                             | Coin Change · Coin Change II                                                                                                                                                                                                      |
| Apr 29 | 416, 494, 746, Knapsack01, UnboundedKnapsack, MultiStageGraph, TribonacciTopDown, TribonacciBottomUp | Partition Equal Subset Sum · Target Sum · Min Cost Climbing Stairs · 0/1 Knapsack (concept) · Unbounded Knapsack (concept) · Multi-Stage Graph (concept) · N-th Tribonacci Number (Top-Down) · N-th Tribonacci Number (Bottom-Up) |
| Apr 24 | 79, 212, 198, 1137                                                                                   | Word Search · Word Search II · House Robber (Map/Array) · Tribonacci                                                                                                                                                              |
| Apr 23 | 208, 684, 207, 210, DSU, CycleDetection, TopologicalSort                                             | Trie · Redundant Connection (DFS+BFS+DSU) · Cycle detection undirected/directed · Topological sort both approaches · DSU from scratch                                                                                             |
| Apr 19 | 733, 210 (DFS + BFS)                                                                                 | Graph DFS on grids · Course Schedule II both approaches                                                                                                                                                                           |
| Apr 13 | 264, 355, 1492                                                                                       | Heap deep dive                                                                                                                                                                                                                    |
| Apr 12 | 1046, 1337                                                                                           | Heap deep dive                                                                                                                                                                                                                    |
| Apr 10 | 23, 215, 295                                                                                         | Heap deep dive                                                                                                                                                                                                                    |
| Apr 9  | 17, 22, 347                                                                                          | Backtracking push before switching focus                                                                                                                                                                                          |
| Apr 8  | 52, 77, 98                                                                                           | Backtracking + BST expansion                                                                                                                                                                                                      |
| Apr 5  | 24, 21, 50, 70, 119, 206, 700, 779                                                                   | Recursion re-solves + BST search                                                                                                                                                                                                  |
| Apr 4  | 131, Sudoku solver, recursion re-solves (24, 206, 344)                                               | Backtracking + recursion expansion                                                                                                                                                                                                |
| Mar 21 | 155 (4 approaches), 622, queue implementations                                                       | Stack & Queue deep dive                                                                                                                                                                                                           |
| Mar 20 | 739, 150, 496, 503, 622                                                                              | Stack & Queue                                                                                                                                                                                                                     |
| Mar 19 | 20, 155                                                                                              | Started Stacks                                                                                                                                                                                                                    |
| Mar 18 | 561, 119, 209, 54, 67, 868, 415, 151, 186, 557                                                       | Big push on Strings & Arrays                                                                                                                                                                                                      |
| Mar 16 | 118, 66, 747, 724, 169, 42, 189, 31, 2, 237                                                          | Arrays, LL cleanup                                                                                                                                                                                                                |
| Mar 14 | 118, 66, 747, 724                                                                                    | Array Day                                                                                                                                                                                                                         |
| Mar 13 | 31, 42, 2, 599, 387, 350, 219, 205, 136                                                              | Arrays, LL & Hashing                                                                                                                                                                                                              |
| Mar 12 | 136, 706, 705, 1009, 69, 2486, 33                                                                    | Very productive day                                                                                                                                                                                                               |
| Mar 11 | 3130, 2130, 21                                                                                       | DP and Linked Lists                                                                                                                                                                                                               |
| Mar 10 | 234, 287, 206, 3129, 19                                                                              | Heavy on Linked Lists                                                                                                                                                                                                             |

---

## Problem Sets

The check marks record practice, including exercises outside the LeetCode profile. A linked number opens representative Java code. ⬜ marks an item for practice. See [progress](DSA_TRACKER.md) for incomplete files and the [problem index](LEETCODE_SOLUTIONS_INDEX.md) for all 350 profile IDs.

**Company abbreviations:** G = Google · A = Amazon · M = Microsoft · Meta = Meta/Facebook · Ap = Apple · B = Bloomberg · Ub = Uber · Ly = LinkedIn · Ad = Adobe · Or = Oracle · Nt = Netflix · Sl = Salesforce · Db = Databricks · DD = DoorDash · Tw = Twitter/X · Wa = Walmart · Sq = Square · Sh = Shopify · By = ByteDance · Ci = Citadel · Bk = Booking.com · At = Atlassian · Ai = Airbnb

<a id="topic-1"></a>

### Arrays & Two Pointers

| #    | Problem                                         | Difficulty | Status | Pattern                           | Companies                |
|------|-------------------------------------------------|------------|--------|-----------------------------------|--------------------------|
| [53](src/arrays/advanced/KadaneAlgorithm.java) | Kadane's Algorithm (Maximum Subarray)           | Medium     | ✅      | Kadane's                          | A, G, M, Ap, B, Meta     |
| [50](src/recursion/PowXN.java) | Pow(x, n)                                       | Medium     | ✅      | Recursion / Binary Exponentiation | A, G, M, Meta            |
| [18](src/twopointer/FourSum.java) | 4Sum                                            | Medium     | ✅      | Two Pointers                      | A, G, M, B               |
| [74](src/binarysearch/advanced/SearchIn2DMatrix.java) | Search a 2D Matrix                              | Medium     | ✅      | Binary Search                     | A, G, Meta               |
| [56](src/interval/MergeIntervals.java) | Merge Overlapping Intervals                     | Medium     | ✅      | Greedy / Sorting                  | A, G, Meta, B            |
| [73](src/arrays/matrix/SetMatrixZeroes.java) | Set Matrix Zeroes                               | Medium     | ✅      | Matrix / Array Manipulation       | A, G, Meta, B            |
| [238](src/arrays/prefix/ProductOfArrayExceptSelf.java) | Product of Array Except Self                    | Medium     | ✅      | Prefix Sum / Prefix Product       | A, G, Meta, M, B         |
| —    | Count Inversions                                | —          | ✅      | Merge Sort / Divide & Conquer     | —                        |
| [493](src/sortalgorithms/ReversePairs.java) | Reverse Pairs                                   | —          | ✅      | Merge Sort / Divide & Conquer     | —                        |
| [1](src/hashing/TwoSum.java) | Two Sum                                         | Easy       | ✅      | Hashing                           | A, G, Ap, M, Meta, Ad, B |
| [11](src/twopointer/ContainerWithMostWater.java) | Container With Most Water                       | Medium     | ✅      | Two Pointers                      | A, G, Meta, B, Ad        |
| [15](src/twopointer/ThreeSum.java) | 3Sum                                            | Medium     | ✅      | Two Pointers                      | A, G, Meta, M, Ad, B     |
| [26](src/arrays101/RemoveDuplicates.java) | Remove Duplicates from Sorted Array             | Easy       | ✅      | Two Pointers                      | A, G, M, Ap              |
| [27](src/arrays101/RemoveElement.java) | Remove Element                                  | Easy       | ✅      | Two Pointers                      | A, G                     |
| [31](src/arrays/rotation/NextPermutation.java) | Next Permutation                                | Medium     | ✅      | Array Manipulation                | G, M, Ap                 |
| [33](src/binarysearch/rotated/SearchRotatedSortedArray.java) | Search in Rotated Sorted Array                  | Medium     | ✅      | Binary Search                     | A, G, M, Meta, B, Ub     |
| [42](src/arrays/prefix/TrappingRainWaterPrefix.java) | Trapping Rain Water                             | Hard       | ✅      | Two Pointers / Stack              | A, G, Ap, B, Meta        |
| [54](src/arrays/matrix/SpiralMatrix.java) | Spiral Matrix                                   | Medium     | ✅      | Matrix Traversal                  | A, G, M, Ap, Meta        |
| [66](src/arrays/basics/PlusOne.java) | Plus One                                        | Easy       | ✅      | Array Manipulation                | G, Ap                    |
| [75](src/sortalgorithms/SortColors.java) | Sort Colors                                     | Medium     | ✅      | Two Pointers                      | A, M, B                  |
| [80](src/arrays101/RemoveDuplicatesFromSortedArrayII.java) | Remove Duplicates from Sorted Array II          | Medium     | ✅      | Two Pointers                      | A, G                     |
| [88](src/arrays101/MergeSortedArray.java) | Merge Sorted Array                              | Easy       | ✅      | Two Pointers                      | A, G, M, Ap, Meta, B     |
| [118](src/arrays/basics/PascalsTriangle.java) | Pascal's Triangle                               | Easy       | ✅      | DP / Simulation                   | A, G, Ap                 |
| [119](src/arrays/basics/PascalsTriangleII.java) | Pascal's Triangle II                            | Easy       | ✅      | DP / Simulation                   | A, G                     |
| [121](src/arrays/greedy/BestTimeToBuyAndSellStock.java) | Best Time to Buy and Sell Stock                 | Easy       | ✅      | Array                             | A, G, M, Ap, B, Meta     |
| [167](src/twopointer/TwoSumII.java) | Two Sum II — Input Array Is Sorted              | Medium     | ✅      | Two Pointers                      | A, G, M                  |
| [169](src/arrays/greedy/MajorityElement.java) | Majority Element                                | Easy       | ✅      | Sorting / Boyer-Moore             | A, G, M, Ap              |
| [189](src/arrays/rotation/RotateArray.java) | Rotate Array                                    | Medium     | ✅      | Array Manipulation                | A, M, B                  |
| [202](src/twopointer/HappyNumber.java) | Happy Number                                    | Easy       | ✅      | Fast & Slow Pointers              | A, G, Ad                 |
| [246](src/twopointer/StrobogrammaticNumber.java) | Strobogrammatic Number                          | Easy       | ✅      | Two Pointers                      | G, Meta                  |
| [283](src/arrays101/MoveZeroes.java) | Move Zeroes                                     | Easy       | ✅      | Two Pointers                      | A, G, M, B, Ad           |
| [287](src/twopointer/FindTheDuplicateNumber.java) | Find the Duplicate Number                       | Medium     | ✅      | Floyd's Cycle                     | A, G, B                  |
| [414](src/arrays101/ThirdMaximumNumber.java) | Third Maximum Number                            | Easy       | ✅      | Tracking                          | A                        |
| [448](src/arrays101/FindAllNumbersDisappearedInAnArray.java) | Find All Numbers Disappeared in an Array        | Easy       | ✅      | Array Traversal                   | A, G                     |
| [457](src/arrays/rotation/CircularArrayLoop.java) | Circular Array Loop                             | Medium     | ✅      | Fast & Slow Pointers              | A                        |
| [485](src/arrays101/MaxConsecutiveOnes.java) | Max Consecutive Ones                            | Easy       | ✅      | Array Traversal                   | A                        |
| [561](src/arrays/greedy/ArrayPartition.java) | Array Partition                                 | Easy       | ✅      | Sorting                           | A                        |
| [724](src/arrays/prefix/FindPivotIndex.java) | Find Pivot Index                                | Easy       | ✅      | Prefix Sum                        | A, G                     |
| [747](src/arrays/greedy/LargestNumberTwiceOthers.java) | Largest Number At Least Twice of Others         | Easy       | ✅      | Array Traversal                   | A                        |
| [1051](src/arrays101/HeightChecker.java) | Height Checker                                  | Easy       | ✅      | Sorting                           | A                        |
| [1089](src/arrays101/DuplicateZeros.java) | Duplicate Zeros                                 | Easy       | ✅      | Two Pointers                      | A, G                     |
| [1295](src/arrays101/FindNumbersWithEvenNumberOfDigits.java) | Find Numbers with Even Number of Digits         | Easy       | ✅      | Array Traversal                   | A                        |
| [1299](src/arrays101/ReplaceElementsWithGreatestElementOnRightSide.java) | Replace Elements with Greatest on Right         | Easy       | ✅      | Reverse Traversal                 | A                        |
| [396](src/arrays/rotation/RotateFunction.java) | Rotate Function                                 | Medium     | ✅      | Array / Math                      | A, G                     |
| [941](src/arrays101/ValidMountainArray.java) | Valid Mountain Array                            | Easy       | ✅      | Array Traversal                   | A                        |
| [977](src/arrays101/SquaresOfASortedArray.java) | Squares of a Sorted Array                       | Easy       | ✅      | Two Pointers                      | A, G, M                  |
| [1346](src/arrays101/CheckIfNAndItsDoubleExist.java) | Check If N and Its Double Exist                 | Easy       | ✅      | Hashing                           | A                        |
| [1480](src/arrays/prefix/RunningSum1d.java) | Running Sum of 1d Array                         | Easy       | ✅      | Prefix Sum                        | A, G                     |
| [1582](src/arrays/matrix/SpecialPositionsInBinaryMatrix.java) | Special Positions in a Binary Matrix            | Easy       | ✅      | Matrix Traversal                  | A                        |
| [1672](src/arrays/basics/RichestCustomerWealth.java) | Richest Customer Wealth                         | Easy       | ✅      | Matrix Traversal                  | A                        |
| 2176 | Count Equal and Divisible Pairs in an Array     | Easy       | ✅      | Array Traversal                   | A                        |
| [2486](src/twopointer/AppendCharacters.java) | Append Characters to String to Make Subsequence | Medium     | ✅      | Two Pointers                      | G                        |
| [3658](src/math/GCDOfOddEvenSums.java) | GCD of Odd and Even Sums                        | Easy       | ✅      | Math                              | G                        |
| [3742](src/dp/grid/MaximumPathScore.java) | Maximum Path Score in a Grid                    | Medium     | ✅      | DP / Grid                         | G                        |
| [3867](src/math/SumOfGCDOfFormedPairs.java) | Sum of GCD of Formed Pairs                      | Medium     | ✅      | Math                              | G                        |

---

<a id="topic-2"></a>

### Sliding Window

| #    | Problem                                                | Difficulty | Status | Pattern                                 | Companies                |
|------|--------------------------------------------------------|------------|--------|-----------------------------------------|--------------------------|
| [3](src/slidingwindow/LongestSubstringWithoutRepeatingCharacters.java) | Longest Substring Without Repeating Characters         | Medium     | ✅      | Sliding Window                          | A, G, M, Ap, Meta, B, Ad |
| [76](src/slidingwindow/MinimumWindowSubstring.java) | Minimum Window Substring                               | Hard       | ✅      | Sliding Window                          | A, G, Meta, B, Ly        |
| [187](src/slidingwindow/RepeatedDNASequence.java) | Repeated DNA Sequences                                 | Medium     | ✅      | Sliding Window + Hashing / Bit Encoding | G, Meta                  |
| [209](src/slidingwindow/MinSizeSubArraySum.java) | Minimum Size Subarray Sum                              | Medium     | ✅      | Sliding Window                          | A, G, M                  |
| 239  | Sliding Window Maximum                                 | Hard       | ✅      | Monotonic Deque                         | A, G, Meta, B            |
| 424  | Longest Repeating Character Replacement                | Medium     | ⬜      | Sliding Window                          | G, Meta, B               |
| 438  | Find All Anagrams in a String                          | Medium     | ⬜      | Sliding Window                          | A, G, Meta, B            |
| 567  | Permutation in String                                  | Medium     | ⬜      | Sliding Window                          | A, G, M, B               |
| [643](src/slidingwindow/MaximumAverageSubarrayI.java) | Maximum Average Subarray I                             | Easy       | ✅      | Sliding Window                          | A, G                     |
| 713  | Subarray Product Less Than K                           | Medium     | ⬜      | Sliding Window                          | A, G                     |
| 904  | Fruit Into Baskets                                     | Medium     | ⬜      | Sliding Window                          | G                        |
| 1004 | Max Consecutive Ones III                               | Medium     | ⬜      | Sliding Window                          | A, G                     |
| 1208 | Get Equal Substrings Within Budget                     | Medium     | ⬜      | Sliding Window                          | G                        |
| 1343 | Number of Sub-arrays of Size K and Average ≥ Threshold | Medium     | ⬜      | Sliding Window                          | A                        |
| 1423 | Maximum Points You Can Obtain from Cards               | Medium     | ⬜      | Sliding Window                          | G, Meta                  |
| 1493 | Longest Subarray of 1's After Deleting One Element     | Medium     | ⬜      | Sliding Window                          | A, G                     |
| 1838 | Frequency of the Most Frequent Element                 | Medium     | ⬜      | Sliding Window                          | A                        |
| 2090 | K Radius Subarray Averages                             | Medium     | ⬜      | Sliding Window                          | A                        |
| [2461](src/slidingwindow/MaxSumOfDistinctSubarray.java) | Maximum Sum of Distinct Subarrays With Length K        | Medium     | ✅      | Sliding Window + HashMap                | A, G                     |

---

<a id="topic-3"></a>

### Strings

> Additional practice files in repo (non-LeetCode): `Anagram`, `Palindrome`, `PalindromeI`, `SplitString`, `SmallestAndLargestSub`, `JavaStringTokens`

| #    | Problem                                                 | Difficulty | Status | Pattern                                 | Companies                |
|------|---------------------------------------------------------|------------|--------|-----------------------------------------|--------------------------|
| —    | Remove All Occurrences of String                        | —          | ⬜      | —                                       | —                        |
| —    | String Compression                                      | —          | ⬜      | —                                       | —                        |
| —    | KMP Algorithm                                           | —          | ⬜      | —                                       | —                        |
| —    | Rabin-Karp                                              | —          | ⬜      | —                                       | —                        |
| [3](src/slidingwindow/LongestSubstringWithoutRepeatingCharacters.java) | Longest Substring Without Repeating Characters          | Medium     | ✅      | Sliding Window                          | A, G, M, Ap, Meta, B, Ad |
| [5](src/dp/palindrome/LongestPalindromicSubstring.java) | Longest Palindromic Substring                           | Medium     | ✅      | DP / Expand Around Center               | A, G, M, Ap, B           |
| 8    | String to Integer (atoi)                                | Medium     | ⬜      | String Parsing                          | A, M, B                  |
| [14](src/strings/basic/LongestCommonPrefix.java) | Longest Common Prefix                                   | Easy       | ✅      | String                                  | A, G, M                  |
| [28](src/strings/advanced/FindIndexOfFirstOccurrence.java) | Find the Index of the First Occurrence in a String      | Easy       | ✅      | Two Pointers                            | A, M                     |
| 49   | Group Anagrams                                          | Medium     | ⬜      | Hashing                                 | A, G, M, Meta, B, Ub     |
| 58   | Length of Last Word                                     | Easy       | ⬜      | String                                  | A, G                     |
| [76](src/slidingwindow/MinimumWindowSubstring.java) | Minimum Window Substring                                | Hard       | ✅      | Sliding Window                          | A, G, Meta, B, Ly        |
| [125](src/strings/pattern/ValidPalindrome.java) | Valid Palindrome                                        | Easy       | ✅      | Two Pointers                            | A, G, M, Meta, Ap        |
| [151](src/strings/basic/ReverseWordsInString.java) | Reverse Words in a String                               | Medium     | ✅      | Two Pointers                            | A, G, M, B               |
| [186](src/strings/basic/ReverseWordsInStringII.java) | Reverse Words in a String II                            | Medium     | ✅      | In-place / O(1) space                   | A, M                     |
| [187](src/slidingwindow/RepeatedDNASequence.java) | Repeated DNA Sequences                                  | Medium     | ✅      | Sliding Window + Hashing / Bit Encoding | G, Meta                  |
| [205](src/strings/pattern/IsomorphicStrings.java) | Isomorphic Strings                                      | Easy       | ✅      | Hashing                                 | A, G                     |
| [242](src/strings/pattern/ValidAnagram.java) | Valid Anagram                                           | Easy       | ✅      | Hashing                                 | A, G, M, Ap              |
| 271  | Encode and Decode Strings                               | Medium     | ⬜      | String                                  | G, A, Meta, Ub           |
| [344](src/strings/basic/ReverseString.java) | Reverse String                                          | Easy       | ✅      | Two Pointers                            | A, G, M                  |
| [408](src/strings/pattern/ValidWordAbbreviation.java) | Valid Word Abbreviation                                 | Easy       | ✅      | Two Pointers                            | G, Meta                  |
| [415](src/strings/basic/AddStrings.java) | Add Strings                                             | Easy       | ✅      | String Math                             | A, G                     |
| 424  | Longest Repeating Character Replacement                 | Medium     | ⬜      | Sliding Window                          | G, Meta, B               |
| [557](src/strings/basic/ReverseWordsInStringIII.java) | Reverse Words in a String III                           | Easy       | ✅      | Two Pointers                            | A, M                     |
| [680](src/strings/pattern/PalindromeII.java) | Valid Palindrome II                                     | Easy       | ✅      | Two Pointers                            | A, G, Meta, B            |
| [796](src/strings/basic/RotatingString.java) | Rotate String                                           | Easy       | ✅      | String                                  | A, G                     |
| [1689](src/strings/advanced/PartitioningIntoMinDeciBinaryNumbers.java) | Partitioning Into Minimum Number of Deci-Binary Numbers | Easy       | ✅      | Greedy                                  | A                        |
| [1758](src/strings/advanced/MinChangesAlternatingBinaryString.java) | Minimum Changes to Make Alternating Binary String       | Easy       | ✅      | String                                  | A                        |

---

<a id="topic-4"></a>

### HashMap / HashSet

| #    | Problem                            | Difficulty | Status | Pattern                  | Companies             |
|------|------------------------------------|------------|--------|--------------------------|-----------------------|
| 49   | Group Anagrams                     | Medium     | ⬜      | Hashing                  | A, G, M, Meta, B, Ub  |
| 128  | Longest Consecutive Sequence       | Medium     | ⬜      | Hashing                  | A, G, Meta, B         |
| [205](src/strings/pattern/IsomorphicStrings.java) | Isomorphic Strings                 | Easy       | ✅      | Hashing                  | A, G                  |
| [217](src/arrays/basics/ContainsDuplicate.java) | Contains Duplicate                 | Easy       | ✅      | Hashing                  | A, G, M, Ap, B        |
| [219](src/hashing/ContainsDuplicatesII.java) | Contains Duplicate II              | Easy       | ✅      | Hashing + Sliding Window | A, G                  |
| [242](src/strings/pattern/ValidAnagram.java) | Valid Anagram                      | Easy       | ✅      | Hashing                  | A, G                  |
| 290  | Word Pattern                       | Easy       | ⬜      | Hashing                  | A, G                  |
| [347](src/heap/TopKFrequentElements.java) | Top K Frequent Elements            | Medium     | ✅      | Hashing + Heap           | A, G, Meta, B, Ub, Ly |
| [349](src/hashing/IntersectionOfArrays.java) | Intersection of Two Arrays         | Easy       | ✅      | Hashing                  | A, G, M               |
| [350](src/hashing/IntersectionOfArraysII.java) | Intersection of Two Arrays II      | Easy       | ✅      | Hashing                  | A, G, Ap, M           |
| 380  | Insert Delete GetRandom O(1)       | Medium     | ⬜      | Hashing + Array          | A, G, Meta, B, Ub     |
| [387](src/hashing/FirstUniqueCharacter.java) | First Unique Character in a String | Easy       | ✅      | Hashing                  | A, G, M, B            |
| 525  | Contiguous Array                   | Medium     | ⬜      | Hashing + Prefix Sum     | A, G, Meta            |
| 560  | Subarray Sum Equals K              | Medium     | ⬜      | Hashing + Prefix Sum     | A, G, Meta, B, Ly     |
| 594  | Longest Harmonious Subsequence     | Easy       | ⬜      | Hashing                  | A                     |
| [599](src/hashing/MinimumIndexSum.java) | Minimum Index Sum of Two Lists     | Easy       | ✅      | Hashing                  | A                     |
| 692  | Top K Frequent Words               | Medium     | ⬜      | Hashing + Heap           | A, G, Meta, B         |
| [705](src/set/designhashset/MyHashSet.java) | Design HashSet                     | Easy       | ✅      | Hashing                  | A, Ap                 |
| [706](src/map/designhashmap/MyHashMap.java) | Design HashMap                     | Easy       | ✅      | Hashing                  | A, Ap                 |
| 763  | Partition Labels                   | Medium     | ⬜      | Greedy + Hashing         | A, G, Meta            |
| 811  | Subdomain Visit Count              | Medium     | ⬜      | Hashing                  | A, B                  |
| 884  | Uncommon Words from Two Sentences  | Easy       | ⬜      | Hashing                  | A, G                  |
| 1002 | Find Common Characters             | Easy       | ⬜      | Hashing                  | A                     |

---

<a id="topic-5"></a>

### Binary Search

| #    | Problem                                                 | Difficulty | Status | Pattern       | Companies            |
|------|---------------------------------------------------------|------------|--------|---------------|----------------------|
| [852](src/binarysearch/advanced/PeakIndexInMountainArray.java) | Peak Index in Mountain Array                            | —          | ✅      | —             | —                    |
| [540](src/binarysearch/advanced/SingleElementInASortedArray.java) | Single Element in Sorted Array                          | —          | ✅      | —             | —                    |
| —    | [Book Allocation (Min Pages)](src/binarysearch/advanced/BookAllocation.java)                             | —          | ✅      | BS on Answer  | —                    |
| —    | Painter's Partition                                     | —          | ⬜      | BS on Answer  | —                    |
| —    | Aggressive Cows                                         | —          | ⬜      | BS on Answer  | —                    |
| [4](src/binarysearch/advanced/MedianOfTwoSortedArrays.java) | Median of 2 Sorted Arrays                               | —          | ✅      | Binary Search | —                    |
| [33](src/binarysearch/rotated/SearchRotatedSortedArray.java) | Search in Rotated Sorted Array                          | Medium     | ✅      | Binary Search | A, G, M, Meta, B, Ub |
| [34](src/binarysearch/advanced/FirstAndLastPosition.java) | Find First and Last Position of Element in Sorted Array | Medium     | ✅      | Binary Search | A, G, M, Meta        |
| [35](src/binarysearch/basics/SearchInsert.java) | Search Insert Position                                  | Easy       | ✅      | Binary Search | A, G, Ap             |
| [69](src/binarysearch/basics/SqrtX.java) | Sqrt(x)                                                 | Easy       | ✅      | Binary Search | A, G, Ap, B          |
| [74](src/binarysearch/advanced/SearchIn2DMatrix.java) | Search a 2D Matrix                                      | Medium     | ✅      | Binary Search | A, G, Meta           |
| [81](src/binarysearch/rotated/SearchRotatedSortedArrayII.java) | Search in Rotated Sorted Array II                       | Medium     | ✅      | Binary Search | A, G, M              |
| [240](src/recursion/SearchA2DMatrixII.java) | Search a 2D Matrix II                                   | Medium     | ✅      | Binary Search | A, G, B              |
| [153](src/binarysearch/rotated/FindMinRotatedArray.java) | Find Minimum in Rotated Sorted Array                    | Medium     | ✅      | Binary Search | A, G, M, Meta, B     |
| [162](src/binarysearch/advanced/FindPeakElement.java) | Find Peak Element                                       | Medium     | ✅      | Binary Search | A, G, M, B           |
| [278](src/binarysearch/basics/FirstBadVersion.java) | First Bad Version                                       | Easy       | ✅      | Binary Search | A, G, M, Meta        |
| [374](src/binarysearch/basics/GuessNumber.java) | Guess Number Higher or Lower                            | Easy       | ✅      | Binary Search | A, G                 |
| [410](src/binarysearch/advanced/SplitArrayLargestSum.java) | Split Array Largest Sum                                 | Hard       | ✅      | BS on Answer  | A, G, Meta           |
| [658](src/binarysearch/advanced/FindKClosestElements.java) | Find K Closest Elements                                 | Medium     | ✅      | Binary Search | A, G, Meta           |
| [704](src/binarysearch/basics/BinarySearch.java) | Binary Search                                           | Easy       | ✅      | Binary Search | A, G, M              |
| [875](src/binarysearch/answer/KokoEatingBananas.java) | Koko Eating Bananas                                     | Medium     | ✅      | BS on Answer  | A, G, Meta           |
| 1011 | Capacity To Ship Packages Within D Days                 | Medium     | ⬜      | BS on Answer  | A, G                 |
| 1283 | Find the Smallest Divisor Given a Threshold             | Medium     | ⬜      | BS on Answer  | G                    |
| 1482 | Minimum Number of Days to Make m Bouquets               | Medium     | ⬜      | BS on Answer  | A, G                 |
| 1760 | Minimum Limit of Balls in a Bag                         | Medium     | ⬜      | BS on Answer  | G                    |
| 1802 | Maximum Value at a Given Index in a Bounded Array       | Medium     | ⬜      | BS on Answer  | A                    |
| 1891 | Cutting Ribbons                                         | Medium     | ⬜      | BS on Answer  | A                    |
| 2187 | Minimum Time to Complete Trips                          | Medium     | ⬜      | BS on Answer  | G                    |
| 2226 | Maximum Candies Allocated to K Children                 | Medium     | ⬜      | BS on Answer  | A                    |
| 2300 | Successful Pairs of Spells and Potions                  | Medium     | ⬜      | Binary Search | A, G                 |
| [3296](src/binarysearch/answer/MinimumNumberOfSecondsToMakeMountainHeightZero.java) | Minimum Number of Seconds to Make Mountain Height Zero  | Medium     | ✅      | BS on Answer  | G                    |

---

<a id="topic-6"></a>

### Linked List

> Additional files in repo: `MyLinkedList`, `SinglyLinkedList`, `SplitCircularLinkedList`, `ListNode`

| #    | Problem                               | Difficulty | Status | Pattern                          | Companies                |
|------|---------------------------------------|------------|--------|----------------------------------|--------------------------|
| —    | Remove Cycle in LL                    | —          | ⬜      | —                                | —                        |
| —    | Flatten LL                            | —          | ⬜      | —                                | —                        |
| [25](src/linkedlist/kgroup/ReverseNodesInKGroup.java) | Reverse Nodes in K Groups             | —          | ✅      | —                                | —                        |
| [2](src/linkedlist/operations/AddTwoNumbers.java) | Add Two Numbers                       | Medium     | ✅      | LL Math                          | A, G, M, Meta, B         |
| [19](src/linkedlist/operations/RemoveNthNodeFromEnd.java) | Remove Nth Node From End of List      | Medium     | ✅      | Two Pointers                     | A, G, M, Meta, Ap        |
| [21](src/linkedlist/operations/MergeTwoSortedLists.java) | Merge Two Sorted Lists                | Easy       | ✅      | Two Pointers                     | A, G, M, Ap, Meta, B     |
| [24](src/recursion/SwapNodesInPairs.java) | Swap Nodes in Pairs                   | Medium     | ✅      | Pointer Manipulation / Recursion | A, G, M                  |
| 61   | Rotate List                           | Medium     | ⬜      | Two Pointers                     | A, M, B                  |
| 82   | Remove Duplicates from Sorted List II | Medium     | ⬜      | Two Pointers                     | A, G                     |
| 83   | Remove Duplicates from Sorted List    | Easy       | ⬜      | Pointer Manipulation             | A, M                     |
| 92   | Reverse Linked List II                | Medium     | ⬜      | Pointer Manipulation             | A, G, M, Meta            |
| 138  | Copy List with Random Pointer         | Medium     | ⬜      | Hashing                          | A, G, Meta, B, M         |
| [141](src/linkedlist/cycles/LinkedListCycle.java) | Linked List Cycle                     | Easy       | ✅      | Fast & Slow Pointers             | A, G, M, Ap, Meta, B     |
| [142](src/linkedlist/cycles/LinkedListCycleII.java) | Linked List Cycle II                  | Medium     | ✅      | Fast & Slow Pointers             | A, G, M, Meta            |
| 143  | Reorder List                          | Medium     | ⬜      | Fast & Slow Pointers             | A, G, Meta, B            |
| 148  | Sort List                             | Medium     | ⬜      | Merge Sort                       | A, G, Meta, B            |
| [160](src/linkedlist/advanced/LinkedListsIntersection.java) | Intersection of Two Linked Lists      | Easy       | ✅      | Two Pointers                     | A, G, M, Meta, B         |
| [206](src/linkedlist/traversal/ReverseLinkedList.java) | Reverse Linked List                   | Easy       | ✅      | Pointer Manipulation             | A, G, M, Ap, Meta, B, Ad |
| [234](src/linkedlist/advanced/PalindromeLinkedList.java) | Palindrome Linked List                | Easy       | ✅      | Fast & Slow Pointers             | A, G, M, Ap, B           |
| [237](src/linkedlist/basic/DeleteNode.java) | Delete Node in a Linked List          | Medium     | ✅      | Pointer Manipulation             | A, M, B                  |
| 328  | Odd Even Linked List                  | Medium     | ⬜      | Pointer Manipulation             | A, G, M                  |
| 445  | Add Two Numbers II                    | Medium     | ⬜      | LL Math                          | B, A                     |
| [707](src/linkedlist/basic/MyLinkedList.java) | Design Linked List                    | Medium     | ✅      | LL Design                        | A, G                     |
| 725  | Split Linked List in Parts            | Medium     | ⬜      | Pointer Manipulation             | A                        |
| [876](src/twopointer/MiddleOfLinkedList.java) | Middle of the Linked List             | Easy       | ✅      | Fast & Slow Pointers             | A, G, M                  |
| [2130](src/linkedlist/traversal/MaximumTwinSumOfLinkedList.java) | Maximum Twin Sum of a Linked List     | Medium     | ✅      | Fast & Slow Pointers             | A, G                     |

---

<a id="topic-7"></a>

### Stack & Queue

> Additional implementations in repo: `ArrayStack`, `ArrayListStack`, `LinkedListStack`, `ArrayQueue`, `ArrayListQueue`, `LinkedListQueue`, `MovingAverage`

| #    | Problem                           | Difficulty | Status | Pattern                | Companies                |
|------|-----------------------------------|------------|--------|------------------------|--------------------------|
| —    | 1st Non-Repeating in Stream       | —          | ⬜      | —                      | —                        |
| —    | Reverse 1st K Elements of Queue   | —          | ⬜      | —                      | —                        |
| —    | Time Needed to Buy Tickets        | —          | ⬜      | —                      | —                        |
| —    | Previous Smaller Element          | —          | ⬜      | —                      | —                        |
| —    | Celebrity Problem                 | —          | ⬜      | —                      | —                        |
| —    | Stock Span                        | —          | ⬜      | —                      | —                        |
| [20](src/stack/ValidParenthesis.java) | Valid Parentheses                 | Easy       | ✅      | Stack                  | A, G, M, Ap, Meta, B, Ad |
| 71   | Simplify Path                     | Medium     | ⬜      | Stack                  | A, G, Meta               |
| 84   | Largest Rectangle in Histogram    | Hard       | ⬜      | Monotonic Stack        | A, G, Meta, B            |
| 85   | Maximal Rectangle                 | Hard       | ⬜      | Monotonic Stack        | A, G, Meta               |
| [102](src/tree/traversal/LevelOrderTraversal.java) | Binary Tree Level Order Traversal | Medium     | ✅      | BFS / Queue            | A, G, M, Meta, B         |
| 127  | Word Ladder                       | Hard       | ⬜      | BFS / Queue            | A, G, Meta, B, Ly        |
| [150](src/stack/ReversePolishNotation.java) | Evaluate Reverse Polish Notation  | Medium     | ✅      | Stack                  | A, B                     |
| [155](src/stack/MinStack.java) | Min Stack                         | Medium     | ✅      | Stack                  | A, G, M, Ap, B, Ad       |
| [207](src/graph/topological/CourseSchedule.java) | Course Schedule                   | Medium     | ✅      | BFS / Topological Sort | A, G, M, Meta, B         |
| 224  | Basic Calculator                  | Hard       | ⬜      | Stack                  | A, G, Meta, B            |
| [225](src/queue/MyQueueUsingStacks.java) | Implement Stack using Queues      | Easy       | ✅      | Queue                  | A, M                     |
| [232](src/queue/MyStackUsingQueue.java) | Implement Queue using Stacks      | Easy       | ✅      | Stack                  | A, M, B                  |
| 286  | Walls and Gates                   | Medium     | ⬜      | BFS / Queue            | A, G, Meta               |
| 394  | Decode String                     | Medium     | ⬜      | Stack                  | A, G, M, B               |
| [496](src/stack/NextGreaterElement.java) | Next Greater Element I            | Easy       | ✅      | Monotonic Stack        | A, G                     |
| [503](src/stack/NextGreaterElementII.java) | Next Greater Element II           | Medium     | ✅      | Monotonic Stack        | A, G, B                  |
| [622](src/queue/MyCircularQueue.java) | Design Circular Queue             | Medium     | ✅      | Queue Design           | A, G                     |
| 641  | Design Circular Deque             | Medium     | ⬜      | Deque Design           | A, G                     |
| [739](src/stack/DailyTemperatures.java) | Daily Temperatures                | Medium     | ✅      | Monotonic Stack        | A, G, Meta, B            |
| 853  | Car Fleet                         | Medium     | ⬜      | Monotonic Stack        | G                        |
| 862  | Shortest Subarray with Sum ≥ K    | Hard       | ⬜      | Monotonic Deque        | G, Meta                  |
| 907  | Sum of Subarray Minimums          | Medium     | ⬜      | Monotonic Stack        | A, G                     |
| 933  | Number of Recent Calls            | Easy       | ⬜      | Queue / Sliding Window | A                        |
| [994](src/graph/traversal/RottingOranges.java) | Rotting Oranges                   | Medium     | ✅      | BFS (multi-source)     | A, G, M, Meta            |
| 1091 | Shortest Path in Binary Matrix    | Medium     | ⬜      | BFS                    | A, G, Meta, B            |

---

<a id="topic-8"></a>

### Heap / Priority Queue

> **30-Day focus:** Day 4 → 215, 1046 &nbsp;·&nbsp; Day 5 → 347, 703, 295

| #    | Problem                                       | Difficulty | Status | Pattern            | Companies             |
|------|-----------------------------------------------|------------|--------|--------------------|-----------------------|
| —    | Heap Sort                                     | —          | ⬜      | —                  | —                     |
| —    | Smallest Range in K Sorted Lists              | —          | ⬜      | —                  | —                     |
| [23](src/heap/MergeKSortedLists.java) | Merge K Sorted Lists                          | Hard       | ✅      | Heap               | A, G, M, Meta, B, Ly  |
| [215](src/heap/KthLargestElement.java) | Kth Largest Element in an Array               | Medium     | ✅      | Heap / QuickSelect | A, G, M, Meta, B      |
| [263](src/math/UglyNumber.java) | Ugly Number                                   | Easy       | ✅      | Heap / Math        | G, A                  |
| [264](src/heap/UglyNumberII.java) | Ugly Number II                                | Medium     | ✅      | Heap / DP          | G, A, B               |
| [295](src/heap/MedianFromDataStreamOptimal.java) | Find Median from Data Stream                  | Hard       | ✅      | Two Heaps          | A, G, M, Meta, B      |
| [347](src/heap/TopKFrequentElements.java) | Top K Frequent Elements                       | Medium     | ✅      | Heap + Hashing     | A, G, Meta, B, Ub, Ly |
| [355](src/heap/Twitter.java) | Design Twitter                                | Medium     | ✅      | Heap               | A, B                  |
| 373  | Find K Pairs with Smallest Sums               | Medium     | ⬜      | Heap               | A, G, B               |
| 378  | Kth Smallest Element in a Sorted Matrix       | Medium     | ⬜      | Heap               | A, G, B               |
| 407  | Trapping Rain Water II                        | Hard       | ⬜      | Heap               | A, G                  |
| 502  | IPO                                           | Hard       | ⬜      | Heap + Greedy      | G                     |
| 621  | Task Scheduler                                | Medium     | ⬜      | Heap + Greedy      | A, G, Meta, B         |
| 630  | Course Schedule III                           | Hard       | ⬜      | Heap + Greedy      | G, B                  |
| 632  | Smallest Range Covering Elements from K Lists | Hard       | ⬜      | Heap               | G                     |
| 703  | Kth Largest Element in a Stream               | Easy       | ⬜      | Heap               | A, G, Ly              |
| [743](src/graph/shortestpath/NetworkDelayTime.java) | Network Delay Time                            | Medium     | ✅      | Heap + Dijkstra's  | A, G, Meta            |
| 778  | Swim in Rising Water                          | Hard       | ⬜      | Heap               | G                     |
| [1046](src/heap/LastStoneWeight.java) | Last Stone Weight                             | Easy       | ✅      | Heap               | A, G                  |
| [1337](src/heap/KWeakestRows.java) | The K Weakest Rows in a Matrix                | Easy       | ✅      | Heap               | A, G                  |
| [1492](src/heap/KthFactorOfN.java) | The Kth Factor of N                           | Medium     | ✅      | Math + Heap        | A                     |

---

<a id="topic-9"></a>

### Trees

> **30-Day focus:** Days 1–3 cover 104, 110, 543, 98, 700, 235, 236, 112, 113
> Additional tree files in repo: `MyBinaryTree` (custom implementation)

| #    | Problem                                          | Difficulty | Status | Pattern                    | Companies         | Roadmap        |
|------|--------------------------------------------------|------------|--------|----------------------------|-------------------|----------------|
| —    | Minimum Distance Between Nodes                   | —          | ⬜      | —                          | —                 | —              |
| [100](src/tree/basic/SameTree.java) | Are 2 Trees Identical                            | —          | ✅      | —                          | —                 | —              |
| —    | Check if BT Mirror of Itself                     | —          | ⬜      | —                          | —                 | —              |
| —    | LCA (generic)                                    | —          | ⬜      | —                          | —                 | —              |
| [105](src/tree/advanced/ConstructBinaryTree.java) | Construct BT from Inorder & Preorder             | —          | ✅      | —                          | —                 | —              |
| [106](src/tree/advanced/ConstructBinaryTree106.java) | Construct BT from Inorder & Postorder            | —          | ✅      | —                          | —                 | —              |
| —    | Flatten BT to LL                                 | —          | ⬜      | —                          | —                 | —              |
| —    | Max Width of BT                                  | —          | ⬜      | —                          | —                 | —              |
| —    | Zig-Zag Traversal                                | —          | ⬜      | —                          | —                 | —              |
| —    | Kth Ancestor                                     | —          | ⬜      | —                          | —                 | —              |
| —    | Recover BST                                      | —          | ⬜      | —                          | —                 | —              |
| —    | BST Iterator                                     | —          | ⬜      | —                          | —                 | —              |
| —    | Flatten BST to Sorted List                       | —          | ⬜      | —                          | —                 | —              |
| —    | Inorder Successor                                | —          | ⬜      | —                          | —                 | —              |
| —    | Inorder Predecessor                              | —          | ⬜      | —                          | —                 | —              |
| —    | Largest BST in BT                                | —          | ⬜      | —                          | —                 | —              |
| —    | Merge 2 BSTs                                     | —          | ⬜      | —                          | —                 | —              |
| —    | Sorted Array to Balanced BST                     | —          | ⬜      | —                          | —                 | —              |
| [94](src/tree/traversal/BinaryTreeInorder.java) | Binary Tree Inorder Traversal                    | Easy       | ✅      | DFS                        | A, G, M, B        | —              |
| [98](src/recursion/ValidateBST.java) | Validate Binary Search Tree                      | Medium     | ✅      | DFS / Recursion            | A, G, M, Meta, B  | Day 2 re-solve |
| [100](src/tree/basic/SameTree.java) | Same Tree                                        | Easy       | ✅      | DFS / BFS                  | A, G, M, B        | —              |
| 101  | Symmetric Tree                                   | Easy       | ⬜      | DFS / BFS                  | A, G, M, B        | —              |
| [102](src/tree/traversal/LevelOrderTraversal.java) | Binary Tree Level Order Traversal                | Medium     | ✅      | BFS                        | A, G, M, Meta, B  | —              |
| [104](src/tree/basic/MaxDepth.java) | Maximum Depth of Binary Tree                     | Easy       | ✅      | DFS                        | A, G, M, Ap, B    | Day 1 re-solve |
| [105](src/tree/advanced/ConstructBinaryTree.java) | Construct Binary Tree from Preorder and Inorder  | Medium     | ✅      | Recursion                  | A, G, M, Meta, B  | —              |
| [106](src/tree/advanced/ConstructBinaryTree106.java) | Construct Binary Tree from Inorder and Postorder | Medium     | ✅      | Recursion                  | A, G, B           | Day 3          |
| [110](src/tree/advanced/BalancedBinaryTree.java) | Balanced Binary Tree                             | Easy       | ✅      | DFS                        | A, G, M, B        | Day 1          |
| [112](src/tree/advanced/PathSum.java) | Path Sum                                         | Easy       | ✅      | DFS                        | A, G, M, B        | Day 3          |
| [113](src/tree/advanced/PathSumII.java) | Path Sum II                                      | Medium     | ✅      | DFS + Backtracking         | A, G, M, B        | Day 3          |
| 116  | Populating Next Right Pointers in Each Node      | Medium     | ⬜      | BFS / Pointer              | A, G, M           | —              |
| 124  | Binary Tree Maximum Path Sum                     | Hard       | ⬜      | DFS                        | A, G, M, Meta, B  | —              |
| [144](src/tree/traversal/BinaryTreePreorder.java) | Binary Tree Preorder Traversal                   | Easy       | ✅      | DFS                        | A, G, M           | —              |
| [145](src/tree/traversal/BinaryTreePostorder.java) | Binary Tree Postorder Traversal                  | Easy       | ✅      | DFS                        | A, G, M           | —              |
| [199](src/tree/traversal/RightSideView.java) | Binary Tree Right Side View                      | Medium     | ✅      | BFS                        | A, G, Meta, B     | —              |
| [222](src/tree/basic/CountNodes.java) | Count Complete Tree Nodes                        | Medium     | ✅      | DFS                        | A, G              | —              |
| [226](src/tree/basic/InvertBinaryTree.java) | Invert Binary Tree                               | Easy       | ✅      | DFS / BFS                  | A, G, M, Ap, B    | —              |
| 230  | Kth Smallest Element in a BST                    | Medium     | ⬜      | DFS                        | A, G, M, Meta, B  | —              |
| [235](src/tree/advanced/LowestCommonAncestorOfBST.java) | Lowest Common Ancestor of a BST                  | Medium     | ✅      | BST Properties             | A, G, M, Meta, B  | Day 2          |
| [236](src/tree/advanced/LowestCommonAncestorOfBinaryTree.java) | Lowest Common Ancestor of a Binary Tree          | Medium     | ✅      | DFS                        | A, G, M, Meta, B  | Day 3          |
| 257  | Binary Tree Paths                                | Easy       | ⬜      | DFS + Backtracking         | A, G              | —              |
| 297  | Serialize and Deserialize Binary Tree            | Hard       | ⬜      | DFS / BFS                  | A, G, Meta, B, Ly | —              |
| 337  | House Robber III                                 | Medium     | ⬜      | DP on Trees                | A, G              | —              |
| 404  | Sum of Left Leaves                               | Easy       | ⬜      | DFS                        | A, G              | —              |
| 437  | Path Sum III                                     | Medium     | ⬜      | DFS + Prefix Sum           | A, G, Meta        | —              |
| 450  | Delete Node in a BST                             | Medium     | ⬜      | BST Properties             | A, G, M           | —              |
| [543](src/tree/advanced/DiameterOfBinaryTree.java) | Diameter of Binary Tree                          | Easy       | ✅      | DFS                        | A, G, Meta, B     | Day 1          |
| 572  | Subtree of Another Tree                          | Easy       | ⬜      | DFS                        | A, G              | —              |
| [700](src/recursion/SearchInBST.java) | Search in a Binary Search Tree                   | Easy       | ✅      | BST Properties / Recursion | A, G              | Day 2 re-solve |
| 814  | Binary Tree Pruning                              | Medium     | ⬜      | DFS                        | G                 | —              |
| 1650 | Lowest Common Ancestor of a Binary Tree III      | Medium     | ⬜      | Two Pointers               | Meta, G           | —              |

---

<a id="topic-10"></a>

### Backtracking

| #   | Problem                               | Difficulty | Status | Pattern             | Companies            |
|-----|---------------------------------------|------------|--------|---------------------|----------------------|
| —   | Knight's Tour                         | —          | ⬜      | —                   | —                    |
| —   | M Coloring                            | —          | ⬜      | —                   | —                    |
| —   | Rat in a Maze                         | —          | ⬜      | —                   | —                    |
| —   | Merge Sort                            | —          | ✅      | Recursion           | A, G                 |
| —   | Count Inversions                      | —          | ✅      | Merge Sort          | —                    |
| [17](src/recursion/backtracking/LetterCombinations.java) | Letter Combinations of a Phone Number | Medium     | ✅      | Backtracking        | A, G, M, Meta, B     |
| [22](src/recursion/backtracking/GenerateParenthesis.java) | Generate Parentheses                  | Medium     | ✅      | Backtracking        | A, G, M, Meta, B, Ub |
| [37](src/recursion/backtracking/SudokuSolver.java) | Sudoku Solver                         | Hard       | ✅      | Backtracking        | A, G, M, Ap          |
| [39](src/recursion/backtracking/CombinationSum.java) | Combination Sum                       | Medium     | ✅      | Backtracking        | A, G, M, B           |
| 40  | Combination Sum II                    | Medium     | ⬜      | Backtracking        | A, G, B              |
| [46](src/recursion/backtracking/Permutations.java) | Permutations                          | Medium     | ✅      | Backtracking        | A, G, M, Meta, B     |
| 47  | Permutations II                       | Medium     | ⬜      | Backtracking        | A, G                 |
| [51](src/recursion/backtracking/NQueens.java) | N-Queens                              | Hard       | ✅      | Backtracking        | A, G, Ap             |
| [52](src/recursion/backtracking/NQueensII.java) | N-Queens II                           | Hard       | ✅      | Backtracking        | A, G                 |
| [77](src/recursion/backtracking/Combinations.java) | Combinations                          | Medium     | ✅      | Backtracking        | A, G, M              |
| [78](src/recursion/backtracking/Subsets.java) | Subsets                               | Medium     | ✅      | Backtracking        | A, G, M, Meta, B     |
| [79](src/recursion/backtracking/WordSearch.java) | Word Search                           | Medium     | ✅      | Backtracking + DFS  | A, G, M, Meta, B     |
| [90](src/recursion/backtracking/SubsetsII.java) | Subsets II                            | Medium     | ✅      | Backtracking        | A, G                 |
| [131](src/recursion/backtracking/PalindromePartitioning.java) | Palindrome Partitioning               | Medium     | ✅      | Backtracking        | A, G, Meta           |
| [212](src/trie/WordSearchII.java) | Word Search II                        | Hard       | ✅      | Backtracking + Trie | A, G, Meta, B        |
| 216 | Combination Sum III                   | Medium     | ⬜      | Backtracking        | A, G                 |
| 491 | Non-decreasing Subsequences           | Medium     | ⬜      | Backtracking        | A, G                 |
| [779](src/recursion/KthSymbolInGrammar.java) | K-th Symbol in Grammar                | Medium     | ✅      | Recursion           | A, G                 |

---

<a id="topic-11"></a>

### Graphs

> **30-Day focus:** Day 6 → 200, 695 &nbsp;·&nbsp; Day 7 → 994, 1091 &nbsp;·&nbsp; Day 8 → 207, 210

#### Graph concept implementations (non-LeetCode)

| Concept                                  | Status | File                                                          |
|------------------------------------------|--------|---------------------------------------------------------------|
| BFS Traversal                            | ✅      | [BFSTraversalInGraph](src/graph/traversal/BFSTraversalInGraph.java)                                    |
| DFS Traversal                            | ✅      | [DFSTraversalInGraph](src/graph/traversal/DFSTraversalInGraph.java)                                    |
| Adjacency Matrix                         | ✅      | [AdjacencyMatrix](src/graph/traversal/AdjacencyMatrix.java)                                        |
| Cycle Detection — Undirected (BFS + DFS) | ✅      | [CycleDetectionUndirectedGraph](src/graph/cycles/CycleDetectionUndirectedGraph.java)                          |
| Cycle Detection — Directed (BFS + DFS)   | ✅      | [CycleDetectionDirectedGraph](src/graph/cycles/CycleDetectionDirectedGraph.java)                            |
| Cycle Detection in 2D Grid               | ✅      | [DetectCycleIn2DGrid](src/graph/cycles/DetectCycleIn2DGrid.java)                                    |
| Topological Sort (DFS)                   | ✅      | [TopologicalSortingDFS](src/graph/topological/TopologicalSortingDFS.java) · [CourseScheduleIIDfs](src/graph/topological/CourseScheduleIIDfs.java)     |
| Topological Sort (BFS / Kahn's)          | ✅      | [TopologicalSortingBFS](src/graph/topological/TopologicalSortingBFS.java) · [CourseScheduleIIBfs](src/graph/topological/CourseScheduleIIBfs.java)     |
| Dijkstra's Algorithm                     | ✅      | [DijkstraAlgorithm](src/graph/shortestpath/DijkstraAlgorithm.java)                                      |
| Prim's Algorithm (MST)                   | ✅      | [PrimsAlgorithm](src/graph/mst/PrimsAlgorithm.java)                                         |
| Kruskal's Algorithm (MST)                | ✅      | [KruskalAlgorithm](src/graph/mst/KruskalAlgorithm.java)                                       |
| Bellman-Ford Algorithm                   | ✅      | [BellmanFordAlgorithm](src/graph/shortestpath/BellmanFordAlgorithm.java) · [BellmanFordAlgorithmEdge](src/graph/shortestpath/BellmanFordAlgorithmEdge.java) |
| Weighted Graph                           | ✅      | [WeightedGraph](src/graph/shortestpath/WeightedGraph.java)                                          |
| Disjoint Set Union (DSU)                 | ✅      | [DisjointSetUnion](src/graph/unionfind/DisjointSetUnion.java)                                       |
| Floyd-Warshall                           | ⬜      | —                                                             |
| Check Bipartite Graph                    | ⬜      | —                                                             |
| Kosaraju (SCCs)                          | ⬜      | —                                                             |

#### LeetCode problems

| #    | Problem                             | Difficulty | Status | Pattern                      | Companies            | Roadmap |
|------|-------------------------------------|------------|--------|------------------------------|----------------------|---------|
| [133](src/graph/advanced/CloneGraph.java) | Clone Graph                         | Medium     | ✅      | DFS / BFS                    | A, G, M, Meta, B     | —       |
| [200](src/graph/traversal/NumberOfIslands.java) | Number of Islands                   | Medium     | ✅      | DFS / BFS                    | A, G, M, Meta, B, Ub | Day 6   |
| [207](src/graph/topological/CourseSchedule.java) | Course Schedule                     | Medium     | ✅      | Topological Sort (BFS + DFS) | A, G, M, Meta, B     | Day 8   |
| [208](src/trie/Trie.java) | Implement Trie (Prefix Tree)        | Medium     | ✅      | Trie                         | A, G, M, Meta, B     | —       |
| [210](src/graph/topological/CourseScheduleII.java) | Course Schedule II                  | Medium     | ✅      | Topological Sort (BFS + DFS) | A, G, Meta, B        | Day 8   |
| 261  | Graph Valid Tree                    | Medium     | ✅      | Union Find / DFS             | A, G, Ly             | —       |
| 269  | Alien Dictionary                    | Hard       | ⬜      | Topological Sort             | A, G, Meta, B, Ai    | —       |
| 286  | Walls and Gates                     | Medium     | ⬜      | BFS                          | A, G, Meta           | —       |
| 323  | Number of Connected Components      | Medium     | ⬜      | Union Find / DFS             | A, G, Ly             | —       |
| [329](src/dp/grid/LongestIncreasingPathInAMatrix.java) | Longest Increasing Path in a Matrix | Hard       | ✅      | DFS + Memoization            | A, G, Meta           | —       |
| 417  | Pacific Atlantic Water Flow         | Medium     | ⬜      | DFS / BFS                    | A, G, B              | —       |
| [547](src/graph/traversal/NumberOfProvinces.java) | Number of Provinces                 | Medium     | ✅      | Union Find / DFS             | A, G, M              | —       |
| [684](src/graph/unionfind/RedundantConnection.java) | Redundant Connection                | Medium     | ✅      | Union Find + DFS + BFS       | A, G                 | —       |
| [695](src/graph/traversal/MaxAreaOfIsland.java) | Max Area of Island                  | Medium     | ✅      | DFS / BFS                    | A, G, Meta           | Day 6   |
| 721  | Accounts Merge                      | Medium     | ⬜      | Union Find / DFS             | A, G, Meta           | —       |
| [733](src/graph/traversal/FloodFill.java) | Flood Fill                          | Easy       | ✅      | DFS on grid                  | A, G, M              | —       |
| [743](src/graph/shortestpath/NetworkDelayTime.java) | Network Delay Time                  | Medium     | ✅      | Dijkstra's                   | A, G, Meta           | —       |
| [787](src/graph/shortestpath/CheapestFlightsWithinKStops.java) | Cheapest Flights Within K Stops     | Medium     | ✅      | Bellman-Ford                 | A, G, Meta           | —       |
| [797](src/graph/traversal/AllPathsSourceTarget.java) | All Paths From Source to Target     | Medium     | ✅      | DFS / Backtracking           | A, G                 | —       |
| 802  | Find Eventual Safe States           | Medium     | ⬜      | DFS                          | G, Meta              | —       |
| 827  | Making A Large Island               | Hard       | ⬜      | DFS                          | A, G                 | —       |
| [994](src/graph/traversal/RottingOranges.java) | Rotting Oranges                     | Medium     | ✅      | BFS (multi-source)           | A, G, M, Meta        | Day 7   |
| 1091 | Shortest Path in Binary Matrix      | Medium     | ⬜      | BFS                          | A, G, Meta, B        | Day 7   |
| [1192](src/graph/cycles/CriticalConInANet.java) | Critical Connections in a Network   | Hard       | ✅ · stub      | Tarjan's / Bridges           | A, G, B              | —       |
| [1559](src/graph/cycles/DetectCycleIn2DGrid.java) | Detect Cycles in 2D Grid            | Medium     | ✅      | DFS                          | G                    | —       |
| [1584](src/graph/mst/MinCostToConnectAllPoints.java) | Min Cost to Connect All Points      | Medium     | ✅      | MST (Prim's)                 | A, G, Meta           | —       |
| [1857](src/graph/topological/LargestColorValueInDirGraph.java) | Largest Color Value in a Directed Graph | Hard   | ✅      | Topological Sort + DP        | G, Meta              | —       |
| [3532](src/graph/traversal/PathExistenceQueries.java) | Path Existence Queries in a Graph I | Medium     | ✅      | Union Find                   | G                    | —       |
| 3534 | Path Existence Queries in a Graph II | Hard      | ✅ · source missing      | Shortest distances                   | G                    | —       |

---

<a id="topic-12"></a>

### Dynamic Programming

> 📁 Additional DP practice files and custom implementations in repo: `Fibonacci`, `FibDP`, `FibDP2`, `BottomUpSum`, `TopDownSum`, `ClimbingStairsDpArray`, `ClimbingStairsDpMap`, `HouseRobberArray`, `HouseRobberMap`, `Knapsack01`, `MinCostClimbingStairs`, `MultiStageGraph`, `PartitionEqualSubSetSum`, `TargetSum`, `UnboundedKnapsack`, `Tribonacci`, `TribonacciBottomUp`, `TribonacciTopDown`, `CoinChange`, `CoinChangeII`, `DeleteAndEarn`, `MaximumPathScore`, `MaxScoreMulOps`, `LongestCommonSubsequence`, `LongestCommonSubstring`, `UniqueBST`, `UniqueBSTII`
>
> For a four-week DP review, alternate [grid states](src/dp/grid/), [game decisions](src/dp/games/) and [intervals](src/dp/interval/).

**Before writing any code on a DP problem, write these four lines as comments:**

```java
// State:      what does dp[i] (or dp[i][j]) represent?
// Transition: how do I compute dp[i] from previous values?
// Base case:  what are the smallest known answers?
// Answer:     where in the dp array does the final answer live?
```

Check the recurrence on a small example before implementing it.

#### DP pattern groups (for quick recognition)

| Pattern                 | Problems                    | Core idea                               |
|-------------------------|-----------------------------|-----------------------------------------|
| **1D Linear DP**        | 70, 198, 213, 91, 1137, 746 | `dp[i]` depends on 1–3 previous states  |
| **Kadane / Subarray**   | 53, 152                     | Track best result ending at index `i`   |
| **Grid DP**             | 62, 63, 64, 931             | `dp[i][j] = top + left`                 |
| **0/1 Knapsack**        | 416, 494                    | Pick or skip — each item used once      |
| **Unbounded Knapsack**  | 322, 518, 279               | Pick or skip — item reuse allowed       |
| **LIS**                 | 300, 673, 1218              | Compare all previous states             |
| **String / 2D DP**      | 1143, 72, 5, 139            | Match / no-match row-column transitions |
| **Counting DP**         | 91, 1155                    | Count number of valid ways              |
| **DP on Trees**         | 337                         | Return multiple states from DFS         |
| **Stock State Machine** | 123, 309, 714               | Buy / sell / hold / cooldown states     |
| **Interval DP**         | 312, palindrome partition   | Try every partition point in `[i, j]`   |

#### Problem list

| #    | Problem                                                   | Difficulty | Status | Pattern             | Companies            |
|------|-----------------------------------------------------------|------------|--------|---------------------|----------------------|
| —    | 0-1 Knapsack                                              | —          | ✅      | 0/1 Knapsack        | —                    |
| —    | Unbounded Knapsack                                        | —          | ✅      | Unbounded Knapsack  | —                    |
| —    | Longest Common Substring                                  | —          | ✅      | String DP           | —                    |
| —    | Palindromic Partitioning (MCM)                            | —          | ⬜      | Interval DP         | —                    |
| [95](src/dp/optimization/UniqueBSTII.java) | Unique Binary Search Trees II                             | Medium     | ✅      | DP                  | G, M                 |
| [96](src/dp/optimization/UniqueBST.java) | Unique Binary Search Trees                                | Medium     | ✅      | DP                  | G, M                 |
| —    | Nth Catalan                                               | —          | ⬜      | —                   | —                    |
| —    | Wildcard Pattern Matching                                 | —          | ⬜      | String DP           | —                    |
| —    | Rod Cutting                                               | —          | ⬜      | —                   | —                    |
| —    | Egg Dropping                                              | —          | ⬜      | —                   | —                    |
| —    | Matrix Chain Multiplication                               | —          | ⬜      | Interval DP         | —                    |
| —    | Longest Bitonic Subsequence                               | —          | ⬜      | LIS                 | —                    |
| [5](src/dp/palindrome/LongestPalindromicSubstring.java) | Longest Palindromic Substring                             | Medium     | ✅      | String DP           | A, G, M, Ap, B       |
| [53](src/arrays/advanced/KadaneAlgorithm.java) | Maximum Subarray                                          | Medium     | ✅      | Kadane's            | A, G, M, Ap, B, Meta |
| 62   | Unique Paths                                              | Medium     | ⬜      | Grid DP             | A, G, M, B           |
| 63   | Unique Paths II                                           | Medium     | ⬜      | Grid DP             | A, G, B              |
| 64   | Minimum Path Sum                                          | Medium     | ⬜      | Grid DP             | A, G, B              |
| [70](src/dp/linear/ClimbingStairsDpArray.java) | Climbing Stairs                                           | Easy       | ✅      | 1D Linear DP        | A, G, M, Ap, B       |
| 72   | Edit Distance                                             | Medium     | ⬜      | String DP           | A, G, M, Meta, B     |
| 91   | Decode Ways                                               | Medium     | ⬜      | Counting DP         | A, G, Meta, B        |
| [509](src/recursion/FibonacciNumber.java) | Fibonacci Number                                          | Easy       | ✅      | 1D Linear DP        | A, G                 |
| [1137](src/dp/linear/Tribonacci.java) | N-th Tribonacci Number                                    | Easy       | ✅      | 1D Linear DP        | A, G                 |
| [123](src/dp/linear/BestTimeToBuyAndSellStockIII.java) | Best Time to Buy and Sell Stock III                       | Hard       | ✅      | Stock State Machine | A, G, Meta, B        |
| 139  | Word Break                                                | Medium     | ⬜      | String DP           | A, G, M, Meta, B     |
| 152  | Maximum Product Subarray                                  | Medium     | ⬜      | Kadane's            | A, G, Ly, B          |
| [198](src/dp/linear/HouseRobberArray.java) | House Robber                                              | Medium     | ✅      | 1D Linear DP        | A, G, M, B, Ad       |
| 213  | House Robber II                                           | Medium     | ⬜      | 1D Linear DP        | A, G                 |
| 221  | Maximal Square                                            | Medium     | ⬜      | Grid DP             | A, G, Meta, B        |
| 279  | Perfect Squares                                           | Medium     | ⬜      | Unbounded Knapsack  | A, G                 |
| 300  | Longest Increasing Subsequence                            | Medium     | ⬜      | LIS                 | A, G, M, Meta, B     |
| 309  | Best Time to Buy and Sell Stock with Cooldown             | Medium     | ⬜      | Stock State Machine | A, G                 |
| 312  | Burst Balloons                                            | Hard       | ⬜      | Interval DP         | A, G, Meta           |
| [322](src/dp/knapsack/CoinChange.java) | Coin Change                                               | Medium     | ✅      | Unbounded Knapsack  | A, G, M, Meta, B, Ad |
| 337  | House Robber III                                          | Medium     | ⬜      | DP on Trees         | A, G                 |
| [416](src/dp/knapsack/PartitionEqualSubSetSum.java) | Partition Equal Subset Sum                                | Medium     | ✅      | 0/1 Knapsack        | A, G                 |
| [494](src/dp/knapsack/TargetSum.java) | Target Sum                                                | Medium     | ✅      | 0/1 Knapsack        | A, G                 |
| [518](src/dp/knapsack/CoinChangeII.java) | Coin Change II                                            | Medium     | ✅      | Unbounded Knapsack  | A, G                 |
| 673  | Number of Longest Increasing Subsequence                  | Medium     | ⬜      | LIS                 | A, G                 |
| 714  | Best Time to Buy and Sell Stock with Transaction Fee      | Medium     | ⬜      | Stock State Machine | A, G                 |
| [740](src/dp/linear/DeleteAndEarn.java) | Delete and Earn                                           | Medium     | ✅      | 1D Linear DP        | A, G                 |
| [746](src/dp/linear/MinCostClimbingStairs.java) | Min Cost Climbing Stairs                                  | Easy       | ✅      | 1D Linear DP        | A, G                 |
| 931  | Minimum Falling Path Sum                                  | Medium     | ⬜      | Grid DP             | A, G                 |
| [1143](src/dp/subsequence/LongestCommonSubsequence.java) | Longest Common Subsequence                                | Medium     | ✅      | String DP           | A, G, M, Meta, B     |
| 1155 | Number of Dice Rolls With Target Sum                      | Medium     | ⬜      | Counting DP         | G                    |
| 1218 | Longest Arithmetic Subsequence of Given Difference        | Medium     | ⬜      | LIS                 | A, G                 |
| 1639 | Number of Ways to Form a Target String Given a Dictionary | Hard       | ⬜      | String DP           | G, Meta              |
| [1770](src/dp/linear/MaxScoreMulOps.java) | Maximum Score from Performing Multiplication Operations   | Medium     | ✅      | 2D DP               | G, Meta              |
| [3129](src/dp/optimization/FindAllPossibleStableArraysI.java) | Find All Possible Stable Binary Arrays I                  | Hard       | ✅      | DP + Prefix Sum     | G                    |
| [3130](src/dp/optimization/FindAllPossibleStableArraysII.java) | Find All Possible Stable Binary Arrays II                 | Hard       | ✅      | DP + Prefix Sum     | G                    |

---

<a id="topic-13"></a>

### Greedy

| #    | Problem                                             | Difficulty | Status | Pattern          | Companies            |
|------|-----------------------------------------------------|------------|--------|------------------|----------------------|
| —    | Indian Coins                                        | —          | ⬜      | —                | —                    |
| —    | Fractional Knapsack                                 | —          | ⬜      | —                | —                    |
| —    | Maximum Length of Pair Chain                        | —          | ⬜      | —                | —                    |
| —    | Activity Selection                                  | —          | ⬜      | —                | —                    |
| —    | Job Scheduling                                      | —          | ⬜      | —                | —                    |
| 45   | Jump Game II                                        | Medium     | ⬜      | Greedy           | A, G, Meta, B        |
| 55   | Jump Game                                           | Medium     | ⬜      | Greedy           | A, G, M, Meta, B     |
| [121](src/arrays/greedy/BestTimeToBuyAndSellStock.java) | Best Time to Buy and Sell Stock                     | Easy       | ✅      | Greedy           | A, G, M, Ap, B, Meta |
| 134  | Gas Station                                         | Medium     | ⬜      | Greedy           | A, G, B              |
| 435  | Non-overlapping Intervals                           | Medium     | ⬜      | Greedy + Sorting | A, G, Meta           |
| 452  | Minimum Arrows to Burst Balloons                    | Medium     | ⬜      | Greedy + Sorting | A, G                 |
| 763  | Partition Labels                                    | Medium     | ⬜      | Greedy + Hashing | A, G, Meta           |
| [1288](src/interval/RemoveCoveredIntervals.java) | Remove Covered Intervals                            | Medium     | ✅      | Greedy + Sorting | A, G                 |
| [1689](src/strings/advanced/PartitioningIntoMinDeciBinaryNumbers.java) | Partitioning Into Min Number of Deci-Binary Numbers | Easy       | ✅      | Greedy           | A                    |

---

<a id="topic-14"></a>

### Trie

| #   | Problem                          | Difficulty | Status | Pattern             | Companies        |
|-----|----------------------------------|------------|--------|---------------------|------------------|
| —   | Implement a Phone Directory      | —          | ⬜      | Trie                | —                |
| —   | Longest String with All Prefixes | —          | ⬜      | Trie                | —                |
| [208](src/trie/Trie.java) | Implement Trie (Prefix Tree)     | Medium     | ✅      | Trie                | A, G, M, Meta, B |
| 211 | Design Add and Search Word       | Medium     | ⬜      | Trie + DFS          | A, G, Meta, B    |
| [212](src/trie/WordSearchII.java) | Word Search II                   | Hard       | ✅      | Trie + Backtracking | A, G, Meta, B    |

---

<a id="topic-15"></a>

### System Design / LLD

| #   | Problem                      | Difficulty | Status | Pattern             | Companies            |
|-----|------------------------------|------------|--------|---------------------|----------------------|
| 146 | LRU Cache                    | Medium     | ⬜      | Doubly LL + HashMap | A, G, M, Meta, B, Ub |
| 460 | LFU Cache                    | Hard       | ⬜      | HashMap + TreeMap   | A, G, Meta           |
| 588 | Design In-Memory File System | Hard       | ⬜      | Trie + HashMap      | A, G, Dropbox        |

---

<a id="topic-16"></a>

### Bit Manipulation

| #    | Problem                             | Difficulty | Status | Pattern          | Companies  |
|------|-------------------------------------|------------|--------|------------------|------------|
| [67](src/strings/basic/AddBinary.java) | Add Binary                          | Easy       | ✅      | Bit Manipulation | A, G, Ap   |
| [136](src/bitmanipulation/SingleNumber.java) | Single Number                       | Easy       | ✅      | XOR              | A, G, M, B |
| 190  | Reverse Bits                        | Easy       | ⬜      | Bit Manipulation | A, Ap, B   |
| 191  | Number of 1 Bits                    | Easy       | ⬜      | Bit Manipulation | A, Ap, B   |
| 231  | Power of Two                        | Easy       | ⬜      | Bit Manipulation | A, G       |
| 268  | Missing Number                      | Easy       | ⬜      | XOR / Math       | A, G, M, B |
| 338  | Counting Bits                       | Easy       | ⬜      | DP + Bits        | A, G       |
| 371  | Sum of Two Integers                 | Medium     | ⬜      | Bit Manipulation | A, G, Meta |
| 461  | Hamming Distance                    | Easy       | ⬜      | XOR              | A, G       |
| 693  | Binary Number with Alternating Bits | Easy       | ⬜      | Bit Manipulation | A          |
| [788](src/math/RotatedDigits.java) | Rotated Digits                      | Medium     | ✅      | Bit Manipulation | A, G       |
| [868](src/bitmanipulation/BinaryGap.java) | Binary Gap                          | Easy       | ✅      | Bit Manipulation | A          |
| [1009](src/bitmanipulation/ComplementBase10Integer.java) | Complement of Base 10 Integer       | Easy       | ✅      | Bit Mask         | A, G       |

---

<a id="topic-17"></a>

### Daily Challenges

| #    | Problem                                                | Difficulty | Status | Pattern             | Companies |
|------|--------------------------------------------------------|------------|--------|---------------------|-----------|
| 1318 | Minimum Flips to Make a OR b Equal to c                | Medium     | ✅      | Bit Manipulation    | A, G      |
| [1536](src/arrays/greedy/MinimumSwaps.java) | Minimum Swaps to Arrange a Binary Grid                 | Medium     | ✅      | Greedy / Simulation | A         |
| [1545](src/recursion/FindKthBit.java) | Find Kth Bit in Nth Binary String                      | Medium     | ✅      | Recursion           | A, G      |
| [1784](src/strings/basic/CheckOneSegment.java) | Check if Binary String Has at Most One Segment of Ones | Easy       | ✅      | String              | A         |
| [1980](src/strings/advanced/FindUniqueBinaryString.java) | Find Unique Binary String                              | Medium     | ✅      | Backtracking        | A, G      |
| 2193 | Minimum Number of Moves to Make Palindrome             | Hard       | ⬜      | Greedy              | G, Meta   |

---

## Multi-Pattern Index

Problems that combine two or more core patterns — useful for recognizing overlaps under pressure.

| Problem                                  | Patterns                         |
|------------------------------------------|----------------------------------|
| LC 219 — Contains Duplicate II           | Hashing + Sliding Window         |
| LC 239 — Sliding Window Maximum          | Sliding Window + Monotonic Deque |
| LC 295 — Find Median from Data Stream    | Two Heaps                        |
| LC 347 — Top K Frequent Elements         | Heap + HashMap                   |
| LC 560 — Subarray Sum Equals K           | Prefix Sum + HashMap             |
| LC 630 — Course Schedule III             | Greedy + Max-Heap                |
| LC 684 — Redundant Connection            | Union-Find + DFS + BFS           |
| LC 743 — Network Delay Time              | Heap + Dijkstra's                |
| LC 212 — Word Search II                  | Trie + Backtracking              |
| LC 1584 — Min Cost to Connect All Points | Heap + MST (Prim's / Kruskal's)  |
---


## Problem-Solving Philosophy

- Brute force first → optimize step by step
- Top-down recursion → bottom-up DP → space optimization
- Add memoization manually after understanding the recurrence
- Recognize patterns across problems (Floyd's cycle, two pointers, prefix sum, XOR)
- For every problem: state the pattern, write time/space complexity, note one mistake made
- Re-solve without notes after 24 hours — if you can't, you don't own the pattern yet
- Write production-quality Java with full Javadoc and labeled test cases

---

## Contributing

Contributions are welcome.

- **Add solutions** — implement unsolved problems following the existing code style
- **Improve code** — optimize existing solutions or add clearer explanations
- **Fix bugs** — report and fix any issues in the code
- **Documentation** — improve comments, README, or add new sections

Workflow: fork → feature branch → changes → test → pull request with a clear description.

---

## License & Disclaimer

Solutions are provided for educational purposes. All problem statements and test cases are the property of LeetCode — please respect their terms of service.

Code in this repository is provided as-is for learning. Use at your own risk.
