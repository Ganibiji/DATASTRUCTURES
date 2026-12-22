"""LeetCode links for the pocket book. "~" = related problem, not the same one."""

SLUGS = """7 reverse-integer
9 palindrome-number
17 letter-combinations-of-a-phone-number
21 merge-two-sorted-lists
25 reverse-nodes-in-k-group
33 search-in-rotated-sorted-array
34 find-first-and-last-position-of-element-in-sorted-array
37 sudoku-solver
41 first-missing-positive
46 permutations
51 n-queens
52 n-queens-ii
61 rotate-list
62 unique-paths
63 unique-paths-ii
74 search-a-2d-matrix
78 subsets
81 search-in-rotated-sorted-array-ii
83 remove-duplicates-from-sorted-list
84 largest-rectangle-in-histogram
90 subsets-ii
92 reverse-linked-list-ii
94 binary-tree-inorder-traversal
98 validate-binary-search-tree
100 same-tree
101 symmetric-tree
102 binary-tree-level-order-traversal
103 binary-tree-zigzag-level-order-traversal
104 maximum-depth-of-binary-tree
105 construct-binary-tree-from-preorder-and-inorder-traversal
108 convert-sorted-array-to-binary-search-tree
110 balanced-binary-tree
112 path-sum
113 path-sum-ii
114 flatten-binary-tree-to-linked-list
116 populating-next-right-pointers-in-each-node
124 binary-tree-maximum-path-sum
129 sum-root-to-leaf-numbers
141 linked-list-cycle
142 linked-list-cycle-ii
143 reorder-list
144 binary-tree-preorder-traversal
145 binary-tree-postorder-traversal
148 sort-list
153 find-minimum-in-rotated-sorted-array
162 find-peak-element
199 binary-tree-right-side-view
202 happy-number
206 reverse-linked-list
226 invert-binary-tree
230 kth-smallest-element-in-a-bst
232 implement-queue-using-stacks
234 palindrome-linked-list
236 lowest-common-ancestor-of-a-binary-tree
240 search-a-2d-matrix-ii
268 missing-number
287 find-the-duplicate-number
297 serialize-and-deserialize-binary-tree
307 range-sum-query-mutable
410 split-array-largest-sum
437 path-sum-iii
442 find-all-duplicates-in-an-array
448 find-all-numbers-disappeared-in-an-array
509 fibonacci-number
543 diameter-of-binary-tree
622 design-circular-queue
637 average-of-levels-in-binary-tree
645 set-mismatch
702 search-in-a-sorted-array-of-unknown-size
704 binary-search
707 design-linked-list
744 find-smallest-letter-greater-than-target
852 peak-index-in-a-mountain-array
876 middle-of-the-linked-list
912 sort-an-array
993 cousins-in-binary-tree
1095 find-in-mountain-array
1155 number-of-dice-rolls-with-target-sum
1295 find-numbers-with-even-number-of-digits
1342 number-of-steps-to-reduce-a-number-to-zero
1672 richest-customer-wealth"""

PROBLEMS = """t2-3/Fibonacci 509
t2-4/BinarySearchRecursive 704
t3-5/ReverseNumber 7
t3-6/Palindrome 9
t3-8/NumberOfSteps 1342
t4-4/RotatedBinarySearch 33
t4-6/BubbleSortRec ~912
t4-7/SelectionSortRec ~912
t4-8/MergeSort 912
t4-9/MergeSortInPlace 912
t4-10/QuickSort 912
t5-2/Subsets 78 90
t5-3/Permutations ~46
t6-1/MazeCount 62
t6-2/MazePaths ~62
t6-3/MazeObstacles ~63
t6-6/PhonePad 17
t6-7/Dice ~1155
t7-2/SinglyInsert ~707
t7-3/SinglyDelete ~707
t8-2/RemoveDuplicates 83
t8-3/MergeSorted 21
t8-4/CycleQuestions 141 142
t8-5/HappyNumber 202
t8-6/MiddleAndMergeSort 876 148
t8-7/BubbleSortList ~148
t8-8/ReverseList 206
t8-9/ReverseBetweenAndPalindrome 92 234
t8-10/ReorderList 143
t8-11/ReverseKGroups 25
t8-12/RotateList 61
t9-5/CircularQueueDemo ~622
t10-1/QueueUsingStacks 232
t10-3/LargestRectangle 84
t11-1/NQueens 51 52
t11-3/SudokuSolver 37
t12-6/BstInsert ~110
t12-7/SortedPopulate ~108
t12-8/Traversals 144 94 145
t12-12/SegmentIdea 307
t12-13/SegmentTreeDemo 307
t13-1/LevelOrder 102
t13-2/AveragesAndSuccessor 637
t13-3/Zigzag 103
t13-4/NextPointers 116
t13-5/RightSideView 199
t13-6/Cousins 993
t13-7/Symmetric 101
t13-8/DepthFirst 144 94 145
t13-9/Diameter 543
t13-10/InvertTree 226
t13-11/MaxDepth 104
t13-12/SortedArrayToBst 108
t13-13/Flatten 114
t13-14/ValidateBst 98
t13-15/LowestCommonAncestor 236
t13-16/KthSmallest 230
t13-17/BuildTree 105
t13-18/SerializeTree 297
t13-19/PathSum 112
t13-20/SumRootToLeaf 129
t13-21/MaxPathSum 124
t13-23/CountPaths 437
t13-24/AllPaths 113
t13-25/LevelOnePractice 100 110
t13-26/DfsStack 144
t14-1/TraceSearch 704
t14-3/BinarySearch 704
t15-1/PeakElement 162 852
t15-5/SmallestLetter 744
t15-6/FirstAndLastPosition 34
t15-7/InfiniteArray 702
t15-8/MountainPeak 852
t15-9/FindInMountain 1095
t15-11/RotatedSearch 33
t15-12/RotatedDuplicates 81
t15-13/RotationCount ~153
t15-15/SplitArray 410
t16-1/RowColMatrix 240
t16-2/SortedMatrix 74
t16-5/BubbleSort ~912
t16-6/SelectionSort ~912
t16-7/InsertionSort ~912
t17-7/EvenDigits 1295
t17-8/RichestCustomer 1672
t17-11/MissingNumber 268
t17-12/FindAllMissing 448
t17-13/FindDuplicate 287
t17-14/FindAllDuplicates 442
t17-15/SetMismatch 645
t17-16/MissingPositive 41"""

_slug = dict(line.split() for line in SLUGS.split("\n"))
_map = {line.split()[0]: line.split()[1:] for line in PROBLEMS.split("\n")}


def links(key):
    out = []
    for item in _map.get(key, []):
        num = item.lstrip("~")
        out.append('<a href="https://leetcode.com/problems/%s/" target="_blank" rel="noopener noreferrer" '
                   'title="Open the question in a new tab">%s %s &#8599;</a>'
                   % (_slug[num], "Similar: LC" if item != num else "LeetCode", num))
    return '<span class="lc">%s</span>' % "".join(out) if out else ""
