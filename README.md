Divide-and-Conquer Algorithms Implementation

A comprehensive implementation of classic divide-and-conquer algorithms with performance metrics and analysis.

Algorithms Implemented

1. MergeSort
Strategy: Divide array into halves, recursively sort, then merge
Optimizations:
    - Linear merge with reusable buffer
    - Insertion sort cutoff for small arrays (n ≤ 16)
    - In-place operations where possible
Time Complexity: Θ(n log n) - Master Theorem Case 2
Space Complexity: O(n) for buffer

2. QuickSort (Robust)
Strategy: Randomized pivot, partition, recursive sort
Optimizations:
    - Randomized pivot selection
    - Recursion on smaller partition, iteration on larger
    - Insertion sort for small arrays
    - Bounded stack depth O(log n)
Time Complexity: Expected Θ(n log n), Worst O(n²)
Space Complexity: O(log n) stack space

3. Deterministic Select (Median-of-Medians)
Strategy: Group by 5, find median of medians as pivot
Optimizations:
    - In-place partitioning
    - Recursion only on needed side
    - Prefer smaller partition for recursion
Time Complexity: Θ(n) - Akra-Bazzi method
Space Complexity: O(log n)

4. Closest Pair of Points (2D)
- **Strategy: Sort by x, recursive split, strip check
- **Optimizations:
    - Pre-sort by x-coordinate
    - Check only 7 neighbors in strip
    - Early termination
Time Complexity: Θ(n log n) - Master Theorem Case 2
Space Complexity: O(n)

 Architecture & Metrics

 Recursion Depth Control
MergeSort: Natural depth log₂n, controlled by base case
QuickSort: Tail recursion optimization, bounded by 2log₂n 
 Select: Recursion depth O(log n) via smaller-first approach
losest Pair: Standard log₂n recursion depth

 Memory Management
- Reusable buffers to minimize allocations
- In-place operations where possible
- Careful array copying strategies

 Metrics Collected
- Recursion depth (maximum)
- Comparison operations
- Memory allocations
- Execution time

Recurrence Analysis

MergeSort
T(n) = 2T(n/2) + Θ(n)
Master Theorem: a=2, b=2, f(n)=Θ(n)
Case 2: f(n) = Θ(n^log_b a) = Θ(n)
∴ T(n) = Θ(n log n)


QuickSort
Expected: T(n) = T(k) + T(n-k-1) + Θ(n)
Akra-Bazzi intuition: With random pivot, splits are balanced in expectation
E[T(n)] = 2T(n/2) + Θ(n) → Θ(n log n) 

Deterministic Select
T(n) ≤ T(⌈n/5⌉) + T(⌊7n/10⌋ + 6) + O(n)
Akra-Bazzi: p ≈ 0.84 where (1/5)^p + (7/10)^p = 1
T(n) = Θ(n^p) = Θ(n)


Closest Pair
T(n) = 2T(n/2) + Θ(n)
Master Theorem: a=2, b=2, f(n)=Θ(n)
Case 2: T(n) = Θ(n log n) 
