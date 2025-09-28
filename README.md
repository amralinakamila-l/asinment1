# Assignment 1: Divide-and-Conquer Algorithms Analysis

## 1. Project Overview

This project implements four classical divide-and-conquer algorithms with **safe recursion patterns**, controlled memory allocation, and detailed performance metrics.

**Algorithms included:**
1. **MergeSort** – stable recursive sorting with linear merging.
2. **QuickSort** – randomized pivot sorting with optimized stack depth.
3. **Deterministic Select (Median-of-Medians)** – linear-time selection algorithm for the k-th smallest element.
4. **Closest Pair of Points (2D)** – geometric divide-and-conquer algorithm finding the closest pair.

Collected **metrics**:
- Execution time
- Recursion depth
- Number of comparisons
- Number of allocations

Metrics are exported to `result.csv` for plotting and analysis.

---

## 2. Architecture Notes

### MergeSort
- **Linear merge** with a reusable buffer to reduce allocations.
- **Small-n cutoff** uses insertion sort for small arrays.
- Recursion depth grows logarithmically (log2(n)).

### QuickSort
- **Randomized pivot** avoids worst-case O(n²).
- **Smaller-first recursion** bounds stack depth ≈ 2*log2(n).
- In-place sorting minimizes allocations.

### Deterministic Select
- **Median-of-Medians pivot** guarantees linear-time selection.
- Recurse only into the needed partition to minimize depth.
- In-place partitioning reduces allocations.

### Closest Pair
- **Divide by x-coordinate** and recursive splitting.
- **Strip check by y-coordinate** compares only 7–8 neighbors.
- Recursion depth grows logarithmically; local arrays only.

---

## 3. Recurrence Analysis

### MergeSort
- Recurrence: `T(n) = 2T(n/2) + Θ(n)` → **Θ(n log n)**
- Observations: Comparisons and allocations grow linearly; execution time follows n log n.

### QuickSort
- Average-case: `T(n) = 2T(n/2) + Θ(n)` → Θ(n log n)
- Worst-case avoided with random pivot.
- Observations: Recursion depth bounded; metrics match expected growth.

### Deterministic Select
- Recurrence: `T(n) = T(n/5) + T(7n/10) + Θ(n)` → **O(n)**
- Observations: Linear time; allocations low due to in-place operations.

### Closest Pair
- Recurrence: `T(n) = 2T(n/2) + Θ(n)` → Θ(n log n)
- Observations: Brute-force matches for small n; divide-and-conquer dominates for large n.

---

## 4. Plots

### 4.1 Execution Time vs n
![Execution Time](Time.png)  
Shows runtime growth for each algorithm. QuickSort and MergeSort ~ n log n, Select ~ n, Closest Pair ~ n log n.

### 4.2 Recursion Depth vs n
![Recursion Depth](Depth.png)  
QuickSort depth is bounded; MergeSort, Closest Pair logarithmic; Select minimal.

### 4.3 Comparisons vs n
![Comparisons](Comparisons.png)  
MergeSort performs more comparisons; QuickSort fluctuates; Select and Closest Pair fewer comparisons.

### 4.4 Allocations vs n
![Allocations](Allocations.png)  
MergeSort moderate (buffer reuse), QuickSort minimal, Select low, Closest Pair grows linearly with n.

> **Note:** Constant-factor effects like caching and GC can affect real execution times.

---

## 5. Summary

- **MergeSort & Closest Pair**: time and depth follow predicted n log n.
- **QuickSort**: stable runtime due to random pivot & smaller-first recursion.
- **Deterministic Select**: linear time confirmed by measurements.
- Metrics align with theory; minor deviations from system-level effects.

