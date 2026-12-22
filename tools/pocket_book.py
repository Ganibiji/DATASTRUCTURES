"""Build pocket-book.html: every program in code/ with a memory line. Run: python tools/pocket_book.py"""
import html
import json
import re
import sys
from pathlib import Path

sys.dont_write_bytecode = True
from java_format import beautify
from java_split import TOKEN, split_main
from leetcode import links
from questions import question

ROOT = Path(__file__).resolve().parent.parent

# file ~ remember ~ key line ~ time ~ space
NOTES = r"""
t1-1/Paradigms ~ Same job 3 ways: procedural = steps, functional = pipeline, OOP = data + method together. ~ filter(even).map(square).sum() ~ O(n) ~ O(1)
t1-2/StackHeapDemo ~ Java copies the reference. Changing through it is seen outside; re-assigning it is not. ~ arr[0] = 99 (seen)  vs  arr = new int[]{...} (lost) ~ O(1) ~ O(1)
t1-3/SalaryBonus ~ A flowchart diamond is an if/else. ~ if (salary > 10000) +2000 else +1000 ~ O(1) ~ O(1)
t1-4/PrimeCheck ~ Factors come in pairs, so stop at the square root. ~ while (c * c <= n) ~ O(√n) ~ O(1)
t1-5/HelloJvm ~ javac makes bytecode, java (JVM) runs it. Objects on heap, locals on stack. ~ javac X.java  →  java X ~ O(1) ~ O(1)
t2-1/CallStackDemo ~ Last call in, first call out. The caller waits until the callee finishes. ~ enter 1→2→3→4→5, exit 5→4→3→2→1 ~ O(depth) ~ O(depth)
t2-2/CountToFive ~ No base case means StackOverflowError. Write the stop line first. ~ if (n == 5) return;  then  print(n + 1) ~ O(n) ~ O(n)
t2-3/Fibonacci ~ Plain recursion repeats work; memo remembers each answer once. ~ f(n) = f(n-1) + f(n-2) ~ O(2ⁿ), memo O(n) ~ O(n)
t2-4/BinarySearchRecursive ~ Check middle, recurse into ONE half. Return the recursive call. ~ m = s + (e - s) / 2 ~ O(log n) ~ O(log n)
t3-1/PrintNumbers ~ Print BEFORE the call = going down (N→1). Print AFTER = coming back (1→N). ~ print; fun(n-1); print ~ O(n) ~ O(n)
t3-2/FactorialSum ~ Factorial stops at 1 (×). Sum stops at 0 (+). ~ n * fact(n-1)   /   n + sum(n-1) ~ O(n) ~ O(n)
t3-3/DigitOps ~ %10 takes the last digit, /10 drops it. ~ (n % 10) + sum(n / 10) ~ O(digits) ~ O(digits)
t3-4/PrePostDecrement ~ Pass --n (new value). n-- passes the OLD value and never ends. ~ good(--n) ✓   bad(n--) ✗ ~ O(n) ~ O(n)
t3-5/ReverseNumber ~ Shift the answer left (×10) and add the last digit. ~ acc = acc * 10 + n % 10 ~ O(digits) ~ O(digits)
t3-6/Palindrome ~ Reverse and compare, or walk two pointers inward. ~ n == rev(n)   |   lo++, hi-- ~ O(digits) ~ O(digits)
t3-7/CountZeros ~ Carry the count down as an argument; return it at the bottom. ~ helper(n / 10, c + 1) ~ O(digits) ~ O(digits)
t3-8/NumberOfSteps ~ Even: halve. Odd: subtract 1. Count each step. ~ n % 2 == 0 ? n / 2 : n - 1 ~ O(log n) ~ O(log n)
t4-1/SortedCheck ~ This pair is in order AND the rest is sorted. ~ arr[i] < arr[i+1] && sorted(arr, i+1) ~ O(n) ~ O(n)
t4-2/LinearSearchRec ~ Index is the argument. Start at 0 for first match, at end for last match. ~ arr[i] == t || find(arr, t, i + 1) ~ O(n) ~ O(n)
t4-3/FindAll ~ Either pass one list down, or make a list per call and addAll on the way up. ~ list.addAll(findAll(arr, t, i + 1)) ~ O(n), per-call lists up to O(n²) ~ O(n)
t4-4/RotatedBinarySearch ~ One half is always sorted. Is the target inside it? ~ if (arr[s] <= arr[m])  // left half sorted ~ O(log n) ~ O(log n)
t4-5/Patterns ~ r = rows, c = column. Print before the call = big row first; after = small row first. ~ c < r ? (r, c+1) : (r-1, 0) ~ O(n²) ~ O(n²)
t4-6/BubbleSortRec ~ Two loops become two arguments: c moves, r shrinks. Biggest sinks to the end. ~ if (arr[c] > arr[c+1]) swap ~ O(n²) ~ O(n²)
t4-7/SelectionSortRec ~ Carry the max index along, then swap it to the end. ~ swap(max, r - 1) ~ O(n²) ~ O(n²)
t4-8/MergeSort ~ Split in half, sort both, merge with two pointers. ~ merge(mergeSort(left), mergeSort(right)) ~ O(n log n) ~ O(n log n) as written
t4-9/MergeSortInPlace ~ Same merge sort on indices [s, e). e is exclusive. ~ if (e - s == 1) return; ~ O(n log n) ~ O(n)
t4-10/QuickSort ~ Pick a pivot; small to the left, big to the right; sort both sides. ~ while (s <= e) { s++ / e-- / swap } ~ avg O(n log n), worst O(n²) ~ O(log n) avg
t5-1/SkipChar ~ Processed + unprocessed: take or skip the first letter. ~ ch == 'a' ? skip(p, rest) : skip(p + ch, rest) ~ O(n²) ~ O(n²)
t5-1/SkipApple ~ startsWith the word → jump over its whole length. ~ if (up.startsWith("apple")) up.substring(5) ~ O(n²) ~ O(n²)
t5-2/Subsets ~ Each element: take it or leave it → 2ⁿ. Iterative: copy every old list and add num. ~ subseq(p + ch, rest); subseq(p, rest); ~ O(n · 2ⁿ) ~ O(n · 2ⁿ)
t5-3/Permutations ~ Insert the next char at every gap of the answer so far. ~ for i in 0..p.length(): p[0,i] + ch + p[i..] ~ O(n · n!) ~ O(n²) call strings
t6-1/MazeCount ~ Ways = ways from going down + ways from going right. Edge row/column = 1. ~ count(r-1, c) + count(r, c-1) ~ O(2^(r+c)) ~ O(r+c)
t6-2/MazePaths ~ The path string records choices; print at the target. Diagonal adds a third choice. ~ path(p + 'D', r-1, c); path(p + 'R', r, c-1) ~ exponential ~ O(r+c)
t6-3/MazeObstacles ~ Blocked cell → just return. ~ if (!maze[r][c]) return; ~ exponential ~ O(r+c)
t6-4/AllPaths ~ Backtracking: mark, explore D R U L, UNMARK. ~ maze[r][c] = false; ...; maze[r][c] = true; ~ exponential ~ O(r·c)
t6-5/AllPathsPrint ~ Same backtracking, also write the step number and reset it to 0. ~ path[r][c] = step; ...; path[r][c] = 0; ~ exponential ~ O(r·c)
t6-6/PhonePad ~ For each letter of the first digit, recurse on the remaining digits. ~ for (char ch : KEYS[d]) pad(p + ch, rest) ~ O(4ⁿ · n) ~ O(n)
t6-7/Dice ~ Choose a face ≤ target, subtract it, stop at 0. ~ for (i = 1; i <= 6 && i <= target; i++) ~ O(6ⁿ) worst ~ O(target)
t7-1/SinglyBasics ~ New node points to old head, then head moves. ~ node.next = head; head = node; ~ insert O(1), display O(n) ~ O(n)
t7-2/SinglyInsert ~ At index: stop one node BEFORE, then re-link. ~ temp.next = new Node(val, temp.next) ~ first/last O(1), index O(n) ~ O(1) per insert
t7-3/SinglyDelete ~ Delete = skip over the node. Remember tail and size. ~ prev.next = prev.next.next ~ first O(1), last/index O(n) ~ O(1)
t7-4/ScopeDemo ~ Moving a variable changes nothing; changing node.next changes the list. ~ for (n = start; n != null; n = n.next) ~ O(n) ~ O(1)
t7-5/DoublyBasics ~ Two links: fix next and the old head's prev. ~ head.prev = node ~ insert O(1), display O(n) ~ O(n)
t7-6/DoublyInsert ~ Insert after p: set 4 links, check p.next is not null. ~ node.next = p.next; p.next = node; node.prev = p; node.next.prev = node; ~ O(n) to find ~ O(1)
t7-7/CircularList ~ tail.next is head. Loop with do-while until back at head. ~ tail.next = node; node.next = head; tail = node; ~ insert O(1), delete O(n) ~ O(1)
t8-1/InsertRecursion ~ Each call returns the (new) node it owns; re-attach it. ~ node.next = insertRec(node.next, val, index - 1) ~ O(n) ~ O(n)
t8-2/RemoveDuplicates ~ Same value next door → skip it, else move on. ~ node.next = node.next.next ~ O(n) ~ O(1)
t8-3/MergeSorted ~ Dummy head; attach the smaller; attach the leftover. ~ tail.next = (a != null) ? a : b; ~ O(n+m) ~ O(1)
t8-4/CycleQuestions ~ Meet with fast/slow. Start: give one pointer a lead of the cycle length. ~ fast = fast.next.next; slow = slow.next; ~ O(n) ~ O(1)
t8-5/HappyNumber ~ Digit-square chain is a linked list: fast/slow, happy if they meet at 1. ~ slow = sq(slow); fast = sq(sq(fast)); ~ O(log n) ~ O(1)
t8-6/MiddleAndMergeSort ~ Slow is the middle. Cut there, sort halves, merge. ~ midPrev.next = null; ~ O(n log n) ~ O(log n)
t8-7/BubbleSortList ~ Bubble sort but swap the NODES: handle head, middle, tail. ~ first.next = second.next; second.next = first; ~ O(n³) (get() walks the list) ~ O(n²) stack
t8-8/ReverseList ~ Save next, point back, step forward. ~ next = cur.next; cur.next = prev; prev = cur; cur = next; ~ O(n) ~ iter O(1), rec O(n)
t8-9/ReverseBetweenAndPalindrome ~ Walk to left, reverse the slice, stitch both ends. Palindrome: reverse second half and compare. ~ last.next = prev; newEnd.next = current; ~ O(n) ~ O(1)
t8-10/ReorderList ~ Find middle, reverse second half, zip the two. ~ middle → reverse → merge alternately ~ O(n) ~ O(1)
t8-11/ReverseKGroups ~ Reverse k, stitch, move prev to the group end, repeat. ~ newEnd.next = current; prev = newEnd; ~ O(n) ~ O(1)
t8-12/RotateList ~ Make it a ring, walk length - k%length, cut. ~ skip = length - (k % length) ~ O(n) ~ O(1)
t9-1/BuiltInStackQueue ~ Stack = LIFO, Queue = FIFO, Deque = both ends. ~ push/pop · add/remove · addFirst/removeLast ~ O(1) each ~ O(n)
t9-2/CustomStackDemo ~ One pointer: ++ptr to push, ptr-- to pop. ~ data[++ptr] = item;  return data[ptr--]; ~ O(1) ~ O(n)
t9-3/DynamicStackDemo ~ Full → double the array, then push. ~ Arrays.copyOf(data, data.length * 2) ~ O(1) amortised ~ O(n)
t9-4/CustomQueueDemo ~ Array queue: remove from front means shift everything left. ~ data[i-1] = data[i] ~ insert O(1), remove O(n) ~ O(n)
t9-5/CircularQueueDemo ~ Indexes wrap with %. No shifting. ~ end = (end + 1) % data.length ~ O(1) ~ O(n)
t9-6/DynamicQueueDemo ~ When full, copy starting from front, then front = 0. ~ temp[i] = data[(front + i) % data.length] ~ O(1) amortised ~ O(n)
t10-1/QueueUsingStacks ~ in-stack and out-stack: pour only when out is empty. ~ if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop()); ~ O(1) amortised ~ O(n)
t10-2/GameOfTwoStacks ~ Take all you can from A, then add B one by one and give A back. ~ while (sum > x && i > 0) sum -= a[--i]; ~ O(n+m) ~ O(1)
t10-3/LargestRectangle ~ Stack of rising bars; a shorter bar closes rectangles. ~ width = stack.isEmpty() ? i : i - stack.peek() - 1 ~ O(n) ~ O(n)
t11-1/NQueens ~ One queen per row; check up, up-left, up-right; undo. ~ board[row][col] = true; recurse; = false; ~ O(n!) search ~ O(n²)
t11-2/NKnights ~ Each cell: place or skip. Only check the 4 squares already filled. ~ offsets (-2,-1) (-1,-2) (-2,1) (-1,2) ~ exponential ~ O(n²)
t11-3/SudokuSolver ~ Find empty cell, try 1-9, recurse, reset to 0, return false. ~ rowStart = row - row % 3 ~ O(9^empty) ~ O(empty)
t12-1/TreeTerms ~ size = 1 + L + R. height = 1 + max (empty = -1). leaf = no children. ~ n == null ? -1 : 1 + max(h(L), h(R)) ~ O(n) ~ O(h)
t12-2/TreeTypes ~ Full: 0 or 2 kids. Perfect: 2^(h+1)-1 nodes. Complete: array indexes have no gap. ~ kids of i = 2i+1, 2i+2 ~ O(n) ~ O(h)
t12-3/LeafFormula ~ Leaves = (nodes with two children) + 1. ~ L = T2 + 1 ~ O(n) ~ O(h)
t12-4/ArrayTree ~ Tree in an array: no pointers, just index maths. ~ left = 2i+1, right = 2i+2, parent = (i-1)/2 ~ O(n) ~ O(n)
t12-5/BinaryTreeDemo ~ Build left then right recursively. Pretty print: right, me, left. ~ display(right, level+1); print; display(left, level+1) ~ O(n) ~ O(h)
t12-6/BstInsert ~ Smaller left, bigger right; fix height on the way back. ~ node.left = insert(value, node.left) ~ O(h) ~ O(h)
t12-7/SortedPopulate ~ Sorted input? Insert the middle first, then each half. ~ insert(nums[mid]) ~ O(n log n) ~ O(log n) stack
t12-8/Traversals ~ Where is ME: Pre = me first, In = middle, Post = last. ~ PRE: N L R · IN: L N R · POST: L R N ~ O(n) ~ O(h)
t12-9/AvlRotations ~ LL → right. RR → left. LR → left child then right. RL → right child then left. ~ |height(L) - height(R)| > 1 → rotate ~ insert O(log n) ~ O(log n)
t12-10/AvlExamples ~ Insert like a BST, then fix the first unbalanced node on the way up. ~ fix(n); return rotate(n); ~ O(log n) per insert ~ O(n)
t12-11/AvlHeight ~ Height = max(L, R) + 1. The +1 goes OUTSIDE max. Update the lower node first. ~ h = Math.max(h(L), h(R)) + 1 ~ O(log n) ~ O(log n)
t12-12/SegmentIdea ~ Query: fully inside → take; fully outside → 0; partial → ask both. ~ return query(left) + query(right) ~ build O(n), query/update O(log n) ~ O(n)
t12-13/SegmentTreeDemo ~ Each node stores the sum of [start, end]. ~ data = left.data + right.data ~ build O(n), query O(log n) ~ O(n)
t12-14/BigIntegerDemo ~ Numbers too big for long: use methods, not + or *. ~ ans = ans.multiply(BigInteger.valueOf(i)) ~ O(n) multiplications ~ grows with digits
t12-15/BigDecimalDemo ~ double is not exact. Build BigDecimal from a STRING. ~ new BigDecimal("0.04") ~ — ~ —
t13-1/LevelOrder ~ BFS with a queue; take size() first = one level. ~ int size = queue.size(); ~ O(n) ~ O(n)
t13-2/AveragesAndSuccessor ~ Level loop + sum / size. Successor = next in the queue after the key. ~ if (n.val == key) break; return queue.peek(); ~ O(n) ~ O(n)
t13-3/Zigzag ~ Deque: flip direction once per LEVEL, not per node. ~ pollFirst+addLast ⇄ pollLast+addFirst ~ O(n) ~ O(n)
t13-4/NextPointers ~ Use the next links of this level to wire the level below. ~ current.right.next = current.next.left ~ O(n) ~ O(1)
t13-5/RightSideView ~ Level order; keep the last one of each level. ~ if (i == size - 1) result.add(n.val) ~ O(n) ~ O(n)
t13-6/Cousins ~ Same level AND not siblings. ~ level(x) == level(y) && !siblings ~ O(n) ~ O(h)
t13-7/Symmetric ~ Compare mirrored pairs in a queue. ~ add L.left, R.right, L.right, R.left ~ O(n) ~ O(n)
t13-8/DepthFirst ~ One walk, three moments: before left, between, after right. ~ pre.add; walk(L); in.add; walk(R); post.add ~ O(n) ~ O(h)
t13-9/Diameter ~ Longest path through me = left height + right height. Return height, record best. ~ best = max(best, l + r) ~ O(n) ~ O(h)
t13-10/InvertTree ~ Swap the two children at every node. ~ left = inv(L); L = inv(R); R = left; ~ O(n) ~ O(h)
t13-11/MaxDepth ~ 1 + deeper child. ~ max(depth(L), depth(R)) + 1 ~ O(n) ~ O(h)
t13-12/SortedArrayToBst ~ Middle is the root; halves are the subtrees. ~ node = a[mid]; left = build(lo, mid-1) ~ O(n) ~ O(log n)
t13-13/Flatten ~ Hook my right subtree to the rightmost of my left, then move left to right. ~ last.right = cur.right; cur.right = cur.left; cur.left = null; ~ O(n) ~ O(1)
t13-14/ValidateBst ~ Every node lives inside a (low, high) range. Checking only children is not enough. ~ valid(L, low, n.val) && valid(R, n.val, high) ~ O(n) ~ O(h)
t13-15/LowestCommonAncestor ~ Found in both sides → I am the answer. Else pass up the non-null. ~ if (left != null && right != null) return root; ~ O(n) ~ O(h)
t13-16/KthSmallest ~ In-order of a BST is sorted: count to k. ~ if (++count == k) return n; ~ O(h + k) ~ O(h)
t13-17/BuildTree ~ Pre-order gives the root; in-order splits left and right. ~ root = preorder[0]; find it in inorder ~ O(n²) ~ O(n²) with copies
t13-18/SerializeTree ~ Pre-order with "null" markers; rebuild in the same order. ~ if (node == null) list.add("null") ~ O(n) ~ O(n)
t13-19/PathSum ~ Subtract on the way down; at a leaf the value must equal what is left. ~ hasPathSum(child, sum - root.val) ~ O(n) ~ O(h)
t13-20/SumRootToLeaf ~ Build the number going down, add at leaves. ~ sum = sum * 10 + node.val ~ O(n) ~ O(h)
t13-21/MaxPathSum ~ Drop negative branches. Record L+me+R, return only ONE side. ~ return max(left, right) + node.val ~ O(n) ~ O(h)
t13-22/PathArray ~ Match array[index] with the node; succeed at a leaf on the last index. ~ node.val != arr[index] → false ~ O(n) ~ O(h)
t13-23/CountPaths ~ Keep the path list; sum backwards from me; remove me on return. ~ path.add; count suffix sums == target; path.remove ~ O(n·h) ~ O(h)
t13-24/AllPaths ~ Add, check leaf, copy the path, remove (backtrack). ~ paths.add(new ArrayList<>(path)) ~ O(n·h) ~ O(h) + output
t13-25/LevelOnePractice ~ Ask left and right, combine at the node. -1 means unbalanced. kth largest = reverse in-order. ~ gcd(a, b) = b == 0 ? a : gcd(b, a % b) ~ O(n) each ~ O(h)
t13-26/DfsStack ~ Stack pre-order: push RIGHT first so left comes out first. ~ push(right); push(left); ~ O(n) ~ O(h)
t14-1/TraceSearch ~ s, e, m: throw away half each time until s > e. ~ target > arr[m] ? s = m+1 : e = m-1 ~ O(log n) ~ O(1)
t14-2/CountSteps ~ How many times can n be halved? That is log₂n (1 billion ≈ 30). ~ n /= 2; k++ ~ O(log n) ~ O(1)
t14-3/BinarySearch ~ The master template. ~ while (start <= end) { mid = start + (end - start) / 2 } ~ O(log n) ~ O(1)
t14-4/OrderAgnosticBS ~ First vs last tells ascending or descending; flip the moves. ~ isAsc = arr[start] < arr[end] ~ O(log n) ~ O(1)
t15-1/PeakElement ~ Going down → peak is here or left. Going up → right. ~ arr[mid] > arr[mid+1] ? end = mid : start = mid+1 ~ O(log n) ~ O(1)
t15-2/CeilingTrace ~ When the loop ends, s = ceiling and e = floor. ~ loop ends with e < s ~ O(log n) ~ O(1)
t15-3/FloorByScan ~ Floor = last element ≤ target. ~ arr[i] <= target → ans = i ~ O(n) ~ O(1)
t15-4/CeilingFloor ~ Not found: ceiling = start, floor = end. ~ return start (ceil) / return end (floor) ~ O(log n) ~ O(1)
t15-5/SmallestLetter ~ Ceiling without equality, wrapping around. ~ letters[start % letters.length] ~ O(log n) ~ O(1)
t15-6/FirstAndLastPosition ~ Found? Save it and keep searching left (first) or right (last). ~ ans = mid; end = mid-1 | start = mid+1 ~ O(log n) ~ O(1)
t15-7/InfiniteArray ~ Double the window until the target fits, then binary search. ~ end = end + (end - start + 1) * 2 ~ O(log n) ~ O(1)
t15-8/MountainPeak ~ Same as peak element. ~ while (start < end), return start ~ O(log n) ~ O(1)
t15-9/FindInMountain ~ Find peak, search up side, then down side. ~ peak → BS(0, p) → BS(p+1, n-1) ~ O(log n) ~ O(1)
t15-11/RotatedSearch ~ Find the pivot (largest), then binary search the right half. ~ target >= nums[0] ? left of pivot : right of pivot ~ O(log n) ~ O(1)
t15-12/RotatedDuplicates ~ start = mid = end all equal: check ends for pivot, then shrink both. ~ start++; end--; ~ O(log n), worst O(n) ~ O(1)
t15-13/RotationCount ~ Rotations = pivot index + 1. ~ return pivot + 1; ~ O(log n) ~ O(1)
t15-15/SplitArray ~ Binary search the ANSWER: between max element and total sum. ~ pieces > m ? start = mid+1 : end = mid ~ O(n log sum) ~ O(1)
t16-1/RowColMatrix ~ Start top-right: bigger than target → go left, smaller → go down. ~ matrix[r][c] < target ? r++ : c-- ~ O(rows + cols) ~ O(1)
t16-2/SortedMatrix ~ Binary search rows on the middle column until 2 rows remain, then pick 1 of 4 parts. ~ while (rStart < rEnd - 1) ~ O(log rows + log cols) ~ O(1)
t16-5/BubbleSort ~ Swap neighbours; no swap in a pass → stop. ~ if (!swapped) break; ~ best O(n), worst O(n²) ~ O(1)
t16-6/SelectionSort ~ Select the max, put it at the end. ~ swap(maxIndex, last) ~ O(n²) ~ O(1)
t16-7/InsertionSort ~ Like sorting cards: slide the new one left until it fits. ~ if (arr[j] < arr[j-1]) swap else break ~ best O(n), worst O(n²) ~ O(1)
t17-2/LinearSearch ~ Check one by one; return index, element or true. ~ for (i...) if (arr[i] == target) return i; ~ O(n) ~ O(1)
t17-3/SearchInStrings ~ Loop charAt(i) or toCharArray(). ~ target == str.charAt(i) ~ O(n) ~ O(1), toCharArray O(n)
t17-4/SearchInRange ~ Same search, loop only start..end. ~ for (i = start; i <= end; i++) ~ O(n) ~ O(1)
t17-5/FindMin ~ Assume first is smallest, challenge it. ~ if (arr[i] < ans) ans = arr[i]; ~ O(n) ~ O(1)
t17-6/SearchIn2DArray ~ Two loops: rows then columns. ~ return new int[]{row, col} ~ O(rows·cols) ~ O(1)
t17-7/EvenDigits ~ Digit count = log10(n) + 1. ~ (int) Math.log10(num) + 1 ~ O(n · digits) ~ O(1)
t17-8/RichestCustomer ~ Sum each row, keep the max. ~ if (sum > ans) ans = sum; ~ O(rows·cols) ~ O(1)
t17-9/CycleSort ~ Numbers 1..N: value v belongs at index v-1. Swap until right, then i++. ~ correct = arr[i] - 1 ~ O(n) ~ O(1)
t17-10/CyclicSort ~ At most n-1 swaps + n moves: still linear. ~ arr[i] != arr[correct] ? swap : i++ ~ O(n) ~ O(1)
t17-11/MissingNumber ~ Range 0..N: value goes to index v; skip N. First mismatch = answer. ~ correct = arr[i] ~ O(n) ~ O(1)
t17-12/FindAllMissing ~ Sort by cycle; every wrong index i means i+1 is missing. ~ ans.add(index + 1) ~ O(n) ~ O(1) + output
t17-13/FindDuplicate ~ The home seat is already taken by the same value → that is the duplicate. ~ else return arr[i]; ~ O(n) ~ O(1)
t17-14/FindAllDuplicates ~ Sort by cycle; values in wrong seats are the duplicates. ~ ans.add(arr[index]) ~ O(n) ~ O(1) + output
t17-15/SetMismatch ~ Wrong seat holds the duplicate; its index+1 is the missing one. ~ {arr[index], index + 1} ~ O(n) ~ O(1)
t17-16/MissingPositive ~ Ignore ≤0 and >N; first wrong seat = answer, else N+1. ~ arr[i] > 0 && arr[i] <= n ~ O(n) ~ O(1)
"""

# traps: things in the file that you should NOT memorise
WARN = {
    "t10-2/GameOfTwoStacks": "course(...) is the original course version and is kept for comparison. It only ever adds a[0]. Memorise fast().",
    "t11-3/SudokuSolver": "courseRowCheck = true switches on a broken row check. Keep it false.",
    "t12-8/Traversals": "capturedPost() is a slip (it calls pre). The correct one is post().",
    "t12-11/AvlHeight": "capturedLeftRotate() / capturedInsert() are wrong on purpose. Use fix() and rotate().",
    "t13-3/Zigzag": "zigzag(root, true) flips on every node, which is wrong. Call it with false.",
    "t13-23/CountPaths": "asCaptured() passes the running sum instead of the target. Use helper().",
    "t3-4/PrePostDecrement": "bad() is broken on purpose.",
    "t3-5/ReverseNumber": "rev1 uses a static sum: reset it before calling again. Prefer rev3.",
    "t13-17/BuildTree": "Assumes all values are different.",
    "t16-1/RowColMatrix": "c starts at matrix.length - 1, so it only works for square matrices. Use matrix[0].length - 1.",
    "t16-2/SortedMatrix": "Needs at least 2 columns: cMid - 1 goes out of range for a single column.",
}

TEMPLATE = Path(__file__).with_name("pocket_template.html")


def icon(name):
    return '<svg aria-hidden="true"><use href="#i-%s"/></svg>' % name


# icon and colour for each entry of PATTERNS, in order
STYLES = [("loop", "#1262d6"), ("search", "#7c3aed"), ("skip", "#16a34a"), ("nodes", "#ea580c"), ("bolt", "#e11d48"),
          ("list", "#2563eb"), ("nodes", "#15803d"), ("stack", "#1d4ed8"), ("loop", "#9333ea")]

ACCENTS = ["#4f46e5", "#0d9488", "#db2777", "#ea580c", "#7c3aed", "#0284c7", "#16a34a", "#e11d48", "#b45309"]

PATTERNS = [
    ("Recursion", "Sorted / count / print problems", "f(n) {\n  if (base) return ...;\n  return work + f(smaller);\n}"),
    ("Binary search", "Sorted, rotated, mountain, min-of-max", "while (s <= e) {\n  int m = s + (e - s) / 2;\n  if (t < a[m]) e = m - 1;\n  else if (t > a[m]) s = m + 1;\n  else return m;\n}"),
    ("Take / skip", "Subsets, strings, dice, phone pad", "f(p, up) {\n  if (up.isEmpty()) { save(p); return; }\n  for (choice : choices)\n    f(p + choice, rest);\n}"),
    ("Backtracking", "Maze, N-Queens, Sudoku", "if (safe) {\n  mark();\n  explore();\n  unmark();\n}"),
    ("Fast & slow", "Middle, cycle, happy number", "while (f != null && f.next != null) {\n  s = s.next;\n  f = f.next.next;\n}"),
    ("Reverse a list", "Reorder, palindrome, k-groups", "while (cur != null) {\n  Node next = cur.next;\n  cur.next = prev;\n  prev = cur;\n  cur = next;\n}"),
    ("Tree DFS", "Depth, diameter, path sum, LCA", "f(node) {\n  if (node == null) return 0;\n  l = f(node.left);\n  r = f(node.right);\n  return combine(l, r, node);\n}"),
    ("Tree BFS", "Level order, views, zigzag", "q.add(root);\nwhile (!q.isEmpty()) {\n  int size = q.size();\n  for (i < size) { poll; add kids; }\n}"),
    ("Cycle sort", "Array holds 1..N or 0..N", "while (i < n) {\n  int c = a[i] - 1;\n  if (a[i] != a[c]) swap(i, c);\n  else i++;\n}"),
]

KEYWORDS = ("abstract boolean break byte case catch char class continue default do double else extends final finally "
            "float for if implements import instanceof int interface long new package private protected public "
            "return short static super switch this throw throws try void while true false null var").split()
HL = re.compile(r'(?P<c>//[^\n]*|/\*.*?\*/)|(?P<s>"(?:\\.|[^"\\\n])*"|\'(?:\\.|[^\'\\\n])+\')|(?P<k>\b(?:%s)\b)|(?P<n>\b\d[\d_]*L?\b)'
                % "|".join(KEYWORDS), re.S)


JS_KEYWORDS = ("async await break case catch class const continue default delete do else export extends false "
               "finally for from function get if import in instanceof let new null of return set static super switch "
               "this throw true try typeof undefined var void while yield").split()
JS_HL = re.compile(r'(?P<c>//[^\n]*|/\*.*?\*/)|(?P<s>"(?:\\.|[^"\\\n])*"|\'(?:\\.|[^\'\\\n])*\'|`(?:\\.|[^`\\])*`)'
                   r'|(?P<k>\b(?:%s)\b)|(?P<n>\b\d[\d_]*n?\b)' % "|".join(JS_KEYWORDS), re.S)


def highlight(code, pattern=None):
    out, pos = [], 0
    for m in (pattern or HL).finditer(code):
        out.append(html.escape(code[pos:m.start()], quote=False))
        out.append('<i class="%s">%s</i>' % (m.lastgroup, html.escape(m.group(), quote=False)))
        pos = m.end()
    out.append(html.escape(code[pos:], quote=False))
    return "".join(out)


def numbered(code, pattern=None):
    """Highlighted code, one <span> per line so the viewer can number them."""
    text = highlight(code.rstrip("\n"), pattern)
    text = re.sub(r'<i class="c">([^<]*)</i>',  # a block comment must not straddle two lines
                  lambda m: "\n".join('<i class="c">%s</i>' % l for l in m.group(1).split("\n")), text)
    return "\n".join("<span>%s</span>" % l for l in text.split("\n"))


def block_end(src, start):
    """Index just past the brace block that opens at or after `start`."""
    depth = 0
    for t in TOKEN.finditer(src, start):
        if t.group() == "{":
            depth += 1
        elif t.group() == "}":
            depth -= 1
            if depth == 0:
                return t.end()
    return len(src)


def cut(src, pattern):
    """Remove the first declaration matching `pattern`, with its body."""
    m = re.search(pattern, src, re.M)
    if not m:
        return src
    head = re.sub(r"(^[ \t]*//.*\n)+\Z", "", src[:m.start()], flags=re.M)  # its comment goes too
    return head + src[block_end(src, m.start()):].lstrip("\n")


def dedent(text):
    lines = text.strip("\n").split("\n")
    pad = min((len(l) - len(l.lstrip()) for l in lines if l.strip()), default=0)
    return "\n".join(l[pad:] for l in lines).strip()


def squeeze(code):
    code = TOKEN.sub(lambda t: "" if t.group().startswith(("//", "/*")) else t.group(), code)
    return "\n".join(l.rstrip() for l in code.split("\n") if l.strip())


def pocket_code(full, chapter):
    core, main = split_main(full)
    core = re.sub(r'^(import|package) .*\n', '', core, flags=re.M)
    m = re.search(r'^(?:public\s+)?class\s+\w+[^\{\n]*\{', core, re.M)
    if m:  # drop the outer class wrapper, keep what is inside and any sibling classes
        end = block_end(core, m.start())
        core = dedent(core[m.end():end - 1]) + "\n" + core[end:]
    # helpers repeated in every file of these chapters are printed once, up front
    if chapter == 13:
        core = cut(core, r'^[ \t]*static class TreeNode\b')
        core = cut(core, r'^[ \t]*static TreeNode build\(Integer\.\.\.')
    if chapter == 8:
        core = cut(core, r'^[ \t]*static class Node\b')
        core = cut(core, r'^[ \t]*static Node of\(int\.\.\.')
        core = cut(core, r'^[ \t]*static String str\(Node')
    core = re.sub(r'\n{3,}', '\n\n', core).strip()
    return squeeze(core), squeeze(dedent(main)) if main else ""


def shared_helpers(file, patterns):
    src = beautify((ROOT / "code" / file).read_text(encoding="utf-8"))
    parts = []
    for p in patterns:
        m = re.search(p, src, re.M)
        parts.append(dedent(src[m.start():block_end(src, m.start())]))
    return "\n\n".join(parts)


def build():
    notes = {}
    for line in NOTES.strip().split("\n"):
        key, *rest = [x.strip() for x in line.split(" ~ ")]
        assert len(rest) == 4, line
        notes[key] = rest

    course = json.loads((ROOT / "data" / "course-content.json").read_text(encoding="utf-8"))
    js = (ROOT / "data" / "problem-statements.js").read_text(encoding="utf-8")
    statements = json.loads(js[js.index("{", js.index("STATEMENTS")):js.rindex("}") + 1])
    chapters, toc, seen, n = [], [], set(), 0
    for ch in course["chapters"]:
        num = int(ch["id"][2:])
        cards = []
        for topic in ch["topics"]:
            for ex in topic.get("code") or []:
                key = ex["file"][:-5]
                remember, keyline, time, space = notes[key]  # KeyError = a program without a note
                seen.add(key)
                n += 1
                full = beautify((ROOT / "code" / ex["file"]).read_text(encoding="utf-8"))
                core, main = pocket_code(full, num)
                body = '<pre class="ln">%s</pre>' % numbered(core) if core else ""
                if main:
                    body += ('<div class="mainbar"><details class="main"%s><summary>main() &ndash; try it</summary>'
                             '<pre class="ln">%s</pre></details><button class="ib expand" type="button" title="Open full code" '
                             'aria-label="Open full code">%s</button></div>') % (
                        "" if core else " open", numbered(main), icon("expand"))
                warn = '<p class="warn">⚠ %s</p>' % html.escape(WARN[key]) if key in WARN else ""
                cards.append(
                    '<article class="card" id="{id}" data-key="{key}"><header><span class="no">{n}</span>'
                    '<h3>{title}<small>{name}.java</small></h3>'
                    '<button class="ib view" type="button" title="View question and code" aria-label="View question and code">{eye}</button>'
                    '<button class="ib mark" type="button" title="Bookmark" aria-label="Bookmark" aria-pressed="false">{mark}</button>'
                    '<button class="got" type="button" aria-pressed="false">{check}Got it</button></header>{lc}'
                    '<div class="secret"><p class="hook">{bulb}<span>{hook}</span></p><p class="keyline"><code>{line}</code></p>{warn}'
                    '<p class="big"><span>Time <b>{time}</b></span><span>Space <b>{space}</b></span></p>'
                    '<div class="code"><button class="ib copy" type="button" title="Copy file" aria-label="Copy file">{copy}</button>'
                    '{body}<template class="src">{full}</template><template class="q">{question}</template><template class="js">{js}</template></div></div>'
                    '<button class="reveal" type="button">Show answer</button></article>'.format(
                        id="p%d" % n, key=key, n=n, title=html.escape(topic["title"]), name=key.split("/")[1],
                        lc=links(key), eye=icon("eye"), mark=icon("mark"), check=icon("check"), bulb=icon("bulb"),
                        copy=icon("copy"), hook=html.escape(remember), line=html.escape(keyline), warn=warn,
                        time=html.escape(time), space=html.escape(space), body=body, full=numbered(full),
                        question=question(key, statements[ex["file"]]),
                        js=numbered((ROOT / "code-js" / (key + ".js")).read_text(encoding="utf-8"), JS_HL)))
        if not cards:
            continue
        extra = ""
        if num == 8:
            extra = shared_helpers("t8-1/InsertRecursion.java", [
                r'^[ \t]*static class Node\b', r'^[ \t]*static Node of\(', r'^[ \t]*static String str\('])
        if num == 13:
            extra = shared_helpers("t13-1/LevelOrder.java", [
                r'^[ \t]*static class TreeNode\b', r'^[ \t]*static TreeNode build\('])
        if extra:
            extra = '<details class="shared"><summary>Helper code used by every program in this chapter</summary><pre>%s</pre></details>' % highlight(extra)
        title = re.sub(r'\s*\(Section.*?\)', '', ch["title"])
        accent = ACCENTS[len(toc) % len(ACCENTS)]
        chapters.append('<section class="chapter" id="%s" style="--a:%s"><h2>%s%s</h2>%s<div class="grid">%s</div></section>' % (
            ch["id"], accent, icon("code"), html.escape(title), extra, "".join(cards)))
        toc.append('<li style="--a:%s"><a href="#%s"><span class="idx">%d</span><span class="name">%s</span>'
                   '<span class="count">%d</span></a></li>' % (accent, ch["id"], len(toc) + 1, html.escape(title), len(cards)))

    on_disk = {p.relative_to(ROOT / "code").as_posix()[:-5] for p in (ROOT / "code").rglob("*.java")}
    assert seen == on_disk, ("missing from book", on_disk - seen)

    patterns = "".join(
        '<div class="pat" style="--a:%s"><div class="pathead"><span class="tile">%s</span><div><h4>%s</h4><p>%s</p></div></div>'
        '<pre>%s</pre></div>' % (colour, icon(shape), a, b, highlight(c))
        for (a, b, c), (shape, colour) in zip(PATTERNS, STYLES))
    page = (TEMPLATE.read_text(encoding="utf-8").replace("@@COUNT@@", str(n)).replace("@@TOC@@", "".join(toc))
            .replace("@@PATTERNS@@", patterns).replace("@@CHAPTERS@@", "".join(chapters)))
    (ROOT / "pocket-book.html").write_text(page, encoding="utf-8", newline="\n")
    print("pocket-book.html: %d programs, %d KB" % (n, len(page.encode("utf-8")) // 1024))


if __name__ == "__main__":
    build()
