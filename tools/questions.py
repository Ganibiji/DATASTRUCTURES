"""The "Question" tab of the pocket book: an example and a diagram for every program.

file ~ input ~ output ~ explanation ~ diagrams
Diagrams are separated by " && ", each "kind:data" with an optional " = caption":
  arr:1,2*,3           boxes, "*" highlights a value
  mat:1,2/3,4*         grid, rows split by "/", "#" is a blocked cell
  tree:3,9,20,null,7   level order, the same form build(...) takes
  list:1,2,3           linked list;  list:1,2,3@1 makes the tail point back to index 1
  bars:2,1,5*,6*       histogram
"""
import html

DATA = r"""
t1-1/Paradigms ~ nums = [1,2,3,4,5,6] ~ 56 ~ Even numbers 2, 4, 6 give 4 + 16 + 36. ~ arr:1,2*,3,4*,5,6*
t1-2/StackHeapDemo ~ a = [1,3,5,9], b = a, a[0] = 99 ~ b = [99,3,5,9] ~ a and b are two names for one array. Re-assigning inside a method does not change it. ~ arr:99*,3,5,9 = one array on the heap, named by both a and b
t1-3/SalaryBonus ~ salary = 10000 ~ 11000 ~ 10000 is not greater than 10000, so the bonus is 1000. ~ -
t1-4/PrimeCheck ~ n = 36 ~ not prime ~ 2 divides 36. Only divisors up to 6 ever need checking. ~ -
t1-5/HelloJvm ~ javac HelloJvm.java, then java HelloJvm ~ Hello from the JVM! ~ javac produces bytecode and the JVM runs it. ~ -
t2-1/CallStackDemo ~ print1(1) ~ enter 1,2,3,4,5 then exit 4,3,2,1 ~ print5 finishes first, then each caller resumes. ~ arr:print5*,print4,print3,print2,print1,main = the stack at its deepest, top on the left
t2-2/CountToFive ~ print(1) ~ 1 2 3 4 5 ~ Each call prints n and passes n + 1 until the base case 5. ~ -
t2-3/Fibonacci ~ n = 7 ~ 13 ~ 0 1 1 2 3 5 8 13. The plain version makes 41 calls for this. ~ tree:5,4,3,3,2,2,1 = top of the recursion tree for fibo(5): the same calls repeat
t2-4/BinarySearchRecursive ~ arr = [1,2,3,4,55,66,78], target = 4 ~ 3 ~ Return the index of the target, or -1 if it is absent. ~ arr:1,2,3,4*,55,66,78
t3-1/PrintNumbers ~ n = 5 ~ 5 4 3 2 1 / 1 2 3 4 5 / 5 4 3 2 1 1 2 3 4 5 ~ Printing before or after the recursive call sets the order. ~ -
t3-2/FactorialSum ~ n = 5 ~ factorial 120, sum 15 ~ 5*4*3*2*1 and 5+4+3+2+1. ~ -
t3-3/DigitOps ~ n = 1342 ~ sum 10, product 24 ~ 1+3+4+2 and 1*3*4*2. ~ arr:1,3,4,2
t3-4/PrePostDecrement ~ good(5) and bad(5) ~ 5 4 3 2 1 / 5 5 5 5 5 ~ bad passes the old value, so n never gets smaller. It is stopped by a call counter. ~ -
t3-5/ReverseNumber ~ n = 1234 ~ 4321 ~ Trailing zeros disappear: 1200 becomes 21. ~ arr:1,2,3,4 = before && arr:4,3,2,1 = after
t3-6/Palindrome ~ n = 12321 ~ true ~ It reads the same in both directions. 123 would be false. ~ arr:1*,2*,3,2*,1*
t3-7/CountZeros ~ n = 30210004 ~ 4 ~ Four of the digits are 0. ~ arr:3,0*,2,1,0*,0*,0*,4
t3-8/NumberOfSteps ~ num = 14 ~ 6 ~ 14, 7, 6, 3, 2, 1, 0. ~ arr:14,7,6,3,2,1,0
t4-1/SortedCheck ~ arr = [1,2,2,3] ~ strict: false, non-decreasing: true ~ The repeated 2 breaks strict order only. ~ arr:1,2*,2*,3
t4-2/LinearSearchRec ~ arr = [2,3,1,4,4,5], target = 4 ~ first 3, last 4, all [3,4] ~ Indexes start at 0. ~ arr:2,3,1,4*,4*,5
t4-3/FindAll ~ arr = [1,2,3,4,4,8], target = 4 ~ [3,4] ~ Reusing one list for two searches would give [3,4,3,4]. ~ arr:1,2,3,4*,4*,8
t4-4/RotatedBinarySearch ~ arr = [5,6,7,8,9,1,2,3], target = 8 ~ 3 ~ The array was sorted, then rotated. Return the index of the target or -1. ~ arr:5,6,7,8*,9,1,2,3
t4-5/Patterns ~ rows = 4 ~ a triangle of 4,3,2,1 stars, then 1,2,3,4 ~ Use recursion for both the rows and the columns. ~ mat:*,*,*,*/*,*,*, /*,*, , /*, , ,  = inverted triangle
t4-6/BubbleSortRec ~ arr = [4,3,2,1] ~ [1,2,3,4] ~ Each pass moves the largest remaining value to the end. ~ arr:4,3,2,1 = before && arr:3,2,1,4* = after pass 1
t4-7/SelectionSortRec ~ arr = [5,1,4,2,8,0,2] ~ [0,1,2,2,4,5,8] ~ Each pass places the largest remaining value at the end. ~ arr:5,1,4,2,8*,0,2 = before && arr:5,1,4,2,2,0,8* = after pass 1
t4-8/MergeSort ~ arr = [8,3,4,12,5,6] ~ [3,4,5,6,8,12] ~ Sort both halves, then merge them. ~ arr:8,3,4 = left half && arr:12,5,6 = right half && arr:3,4,5,6,8,12 = merged
t4-9/MergeSortInPlace ~ arr = [9,8,7,6,5,4], range [1,5) ~ [9,5,6,7,8,4] ~ Only indexes 1 to 4 are sorted. The end index is excluded. ~ arr:9,8*,7*,6*,5*,4 = before && arr:9,5*,6*,7*,8*,4 = after
t4-10/QuickSort ~ nums = [10,80,30,90,40,50,70] ~ [10,30,40,50,70,80,90] ~ The middle element is used as the pivot. ~ arr:10,80,30,90*,40,50,70 = first pivot
t5-1/SkipChar ~ "baccad" ~ "bccd" ~ Every 'a' is removed. ~ arr:b,a*,c,c,a*,d
t5-1/SkipApple ~ "bacapplecdah" ~ "baccdah" ~ The whole word "apple" is skipped. ~ -
t5-2/Subsets ~ arr = [1,2,3] ~ [] [1] [2] [1,2] [3] [1,3] [2,3] [1,2,3] ~ Each element is either taken or left, so there are 8 subsets. ~ tree:-,a,-,ab,a,b,- = take or skip "a", then "b"
t5-3/Permutations ~ "abc" ~ cba bca bac cab acb abc ~ 3 letters give 3! = 6 orderings. ~ -
t6-1/MazeCount ~ 3 x 3 grid ~ 6 ~ Count routes from the top-left to the bottom-right, moving only right or down. ~ mat:S, , / , , / , ,E
t6-2/MazePaths ~ 3 x 3 grid ~ 6 paths; 13 with diagonals ~ D = down, R = right. In the diagonal version D = diagonal, V = down, H = right. ~ mat:S, , / , , / , ,E
t6-3/MazeObstacles ~ 3 x 3 grid with the centre blocked ~ DDRR, RRDD ~ Blocked cells cannot be entered. ~ mat:S, , / ,#, / , ,E
t6-4/AllPaths ~ 3 x 3 grid, moves D R U L ~ 12 paths ~ A cell cannot be visited twice on one path. ~ mat:S, , / , , / , ,E
t6-5/AllPathsPrint ~ 3 x 3 grid ~ every path with its step matrix ~ Each cell shows the step at which it was entered; 0 means not used. ~ mat:1,0,0/2,0,0/3,4,5 = path DDRR
t6-6/PhonePad ~ digits = "23" ~ [ad,ae,af,bd,be,bf,cd,ce,cf] ~ This example uses the real keypad. ~ arr:2 abc,3 def
t6-7/Dice ~ target = 4 ~ 1111 112 121 13 211 22 31 4 ~ Order matters: 13 and 31 are different. ~ -
t7-1/SinglyBasics ~ insert at front: 3, 2, 8, 17 ~ 17 -> 8 -> 2 -> 3 ~ Each insert becomes the new head. ~ list:17,8,2,3
t7-2/SinglyInsert ~ insert 100 at index 3 ~ 17 -> 8 -> 2 -> 100 -> 3 -> 99 ~ Indexes start at 0. ~ list:17,8,2,3,99 = before && list:17,8,2,100*,3,99 = after
t7-3/SinglyDelete ~ delete first, then last, then index 2 ~ 8 -> 2 -> 3 ~ 17, 99 and 100 are removed. ~ list:17*,8,2,100*,3,99* = before && list:8,2,3 = after
t7-4/ScopeDemo ~ node walks two steps, then node.value = 77 ~ 3 -> 5 -> 77 -> 9 ~ Moving node leaves head alone; changing its value changes the list. ~ list:3,5,77*,9
t7-5/DoublyBasics ~ insert at front: 3, 2, 8, 17 ~ forward 17 8 2 3, reverse 3 2 8 17 ~ Each node links both ways. ~ list:17,8,2,3 = next links (each node also has prev)
t7-6/DoublyInsert ~ insert 65 after the value 8 ~ 17 -> 8 -> 65 -> 2 -> 3 -> 99 ~ Four links change. ~ list:17,8,2,3,99 = before && list:17,8,65*,2,3,99 = after
t7-7/CircularList ~ insert 23, 3, 19, 75 then delete 19 ~ 23 -> 3 -> 75 ~ The tail points back to the head. ~ list:23,3,19*,75@0
t8-1/InsertRecursion ~ list = [3,5,9,1], insert 7 at index 3 ~ [3,5,9,7,1] ~ Indexes start at 0. ~ list:3,5,9,1 = before && list:3,5,9,7*,1 = after
t8-2/RemoveDuplicates ~ head = [1,1,2,3,3,3] ~ [1,2,3] ~ Keep one copy of each value. The list is already sorted. ~ list:1,1*,2,3,3*,3* = input && list:1,2,3 = output
t8-3/MergeSorted ~ a = [1,3,5], b = [1,2,9,14] ~ [1,1,2,3,5,9,14] ~ Both lists are sorted. ~ list:1,3,5 = a && list:1,2,9,14 = b && list:1,1,2,3,5,9,14 = merged
t8-4/CycleQuestions ~ list 1..8, tail linked back to node 4 ~ cycle yes, length 5, starts at 4 ~ Use no extra memory. ~ list:1,2,3,4*,5,6,7,8@3
t8-5/HappyNumber ~ n = 19 ~ true ~ 19 gives 82, 68, 100, then 1. ~ list:19,82,68,100,1
t8-6/MiddleAndMergeSort ~ head = [1,2,3,4,5,6] ~ middle node is 4 ~ With two middles, return the second. ~ list:1,2,3,4*,5,6
t8-7/BubbleSortList ~ head = [7,6,5,4,3,2,1] ~ [1,2,3,4,5,6,7] ~ Re-link the nodes; do not just swap values. ~ list:7,6,5,4,3,2,1 = input && list:1,2,3,4,5,6,7 = output
t8-8/ReverseList ~ head = [5,4,3,2,1] ~ [1,2,3,4,5] ~ Flip every next pointer. ~ list:5,4,3,2,1 = input && list:1,2,3,4,5 = output
t8-9/ReverseBetweenAndPalindrome ~ head = [1,2,3,4,5], left = 2, right = 4 ~ [1,4,3,2,5] ~ Positions start at 1. A palindrome such as [1,2,3,2,1] gives true. ~ list:1,2*,3*,4*,5 = input && list:1,4*,3*,2*,5 = output
t8-10/ReorderList ~ head = [1,2,3,4] ~ [1,4,2,3] ~ First, last, second, second last. ~ list:1,2,3,4 = input && list:1,4,2,3 = output
t8-11/ReverseKGroups ~ head = [1,2,3,4,5,6,7,8], k = 3 ~ [3,2,1,6,5,4,7,8] ~ A final group shorter than k stays as it is. ~ list:1,2,3,4,5,6,7,8 = input && list:3,2,1,6,5,4,7,8 = output
t8-12/RotateList ~ head = [1,2,3,4,5], k = 2 ~ [4,5,1,2,3] ~ Each rotation moves the last node to the front. ~ list:1,2,3,4*,5* = input && list:4*,5*,1,2,3 = output
t9-1/BuiltInStackQueue ~ push 34,45,2,9,18 and pop twice ~ 18, 9 ~ A stack is last in, first out. A queue with 3,6,5 removes 3 first. ~ arr:34,45,2,9*,18* = stack, top on the right
t9-2/CustomStackDemo ~ size 5; push 34,45,2,9,18, then 89 ~ push(89) returns false ~ The array is full. peek() is 18. ~ arr:34,45,2,9,18*
t9-3/DynamicStackDemo ~ size 5; push six values ~ capacity 10, top 89 ~ The array doubles when full. ~ arr:34,45,2,9,18,89*, , , ,
t9-4/CustomQueueDemo ~ insert 3,6,5,19,1 then remove ~ removes 3, leaving 6 5 19 1 ~ First in, first out. ~ arr:3*,6,5,19,1 = front on the left
t9-5/CircularQueueDemo ~ capacity 5; remove one, insert 133 ~ 6 5 19 1 133, front = 1, end = 1 ~ The new value wraps into the free slot at index 0. ~ arr:133*,6,5,19,1 = the underlying array
t9-6/DynamicQueueDemo ~ capacity 5; 5 inserts, 1 remove, then 133 and 7 ~ 6 5 19 1 133 7, capacity 10 ~ Growing copies the items starting from the front. ~ arr:6,5,19,1,133,7*, , , ,
t10-1/QueueUsingStacks ~ add 1..5, then remove twice ~ 1, 2, then peek 3 ~ Use only stack operations. ~ arr:5,4,3,2,1* = in-stack after adding && arr:1*,2,3,4,5 = out-stack, poured in reverse
t10-2/GameOfTwoStacks ~ x = 10, a = [4,2,4,6,1], b = [2,1,8,5] ~ 4 ~ Take 4, 2 from a and 2, 1 from b: total 9. ~ arr:4*,2*,4,6,1 = stack a, top on the left && arr:2*,1*,8,5 = stack b
t10-3/LargestRectangle ~ heights = [2,1,5,6,2,3] ~ 10 ~ Bars of height 5 and 6 give 5 x 2. ~ bars:2,1,5*,6*,2,3
t11-1/NQueens ~ n = 4 ~ 2 solutions ~ No two queens share a row, column or diagonal. ~ mat:.,Q*,.,./.,.,.,Q*/Q*,.,.,./.,.,Q*,. = one solution
t11-2/NKnights ~ 4 x 4 board, 4 knights ~ 412 ways ~ No knight may attack another. ~ mat:K*,K*,K*,K*/.,.,.,./.,.,.,./.,.,.,. = one way
t11-3/SudokuSolver ~ a 9 x 9 board with blank cells ~ the filled board ~ Every row, column and 3 x 3 box holds 1 to 9 once. ~ mat:3, ,6,5, ,8,4, , /5,2, , , , , , , / ,8,7, , , , ,3,1/ , ,3, ,1, , ,8, /9, , ,8,6,3, , ,5/ ,5, , ,9, ,6, , /1,3, , , , ,2,5, / , , , , , , ,7,4/ , ,5,2, ,6,3, ,
t12-1/TreeTerms ~ the tree below ~ size 8, height 3, leaves 4 ~ Height counts edges from the root to the deepest leaf. ~ tree:5,6,8,14,null,9,11,null,null,3,4
t12-2/TreeTypes ~ root with two children ~ full, complete and perfect ~ A lone left child is complete but not full. ~ tree:1,2,3 = perfect && tree:1,2 = complete, not full && tree:1,null,2,null,3 = neither
t12-3/LeafFormula ~ root with two children ~ leaves 2, two-child nodes 1 ~ Leaves are always two-child nodes + 1. ~ tree:1,2*,3*
t12-4/ArrayTree ~ tree = [5,6,8,9,null,11] ~ children of index 0 are 6 and 8 ~ Left child is at 2i+1, right child at 2i+2. ~ arr:5,6,8,9,null,11 = array && tree:5,6,8,9,null,11 = the same tree
t12-5/BinaryTreeDemo ~ 15 true 6 true 8 false true 10 ... ~ the tree printed with indentation ~ true means "this node has that child", then comes its value. ~ tree:15,6,9,8,14,null,null,null,10
t12-6/BstInsert ~ insert 5,2,7,1,4,6,9,8,3,10 ~ balanced = true ~ Smaller values go left, bigger go right. ~ tree:5,2,7,1,4,6,9,null,null,3,null,null,null,8,10
t12-7/SortedPopulate ~ nums = 1..10 ~ height 3 instead of 9 ~ One by one builds a chain; middle first stays balanced. ~ tree:6,3,9,2,5,8,10,1,null,4,null,7 = middle-first result
t12-8/Traversals ~ the tree below ~ pre 10 20 15 13 12, in 15 20 13 10 12, post 15 13 20 12 10 ~ The order says when the node itself is visited. ~ tree:10,20,12,15,13
t12-9/AvlRotations ~ insert 30, 20, 10 ~ root 20, left 10, right 30 ~ A left-left case needs one right rotation. ~ tree:30,20,null,10 = unbalanced && tree:20,10,30 = after rotation
t12-10/AvlExamples ~ insert 45 into the tree of 30,5,35,32,40 ~ level order 35 30 40 5 32 45 ~ The first unbalanced node on the way up is rotated. ~ tree:30,5,35,null,null,32,40 = before && tree:35,30,40,5,32,null,45 = after
t12-11/AvlHeight ~ insert 0..999 in order ~ height 9 ~ A plain search tree would have height 999. ~ tree:3,1,5,0,2,4,6 = sorted input stays balanced
t12-12/SegmentIdea ~ a = [3,8,7,6,-2,-8,4,9], sum of [2,6] ~ 7 ~ After setting index 3 to 14 it becomes 15. ~ arr:3,8,7*,6*,-2*,-8*,4*,9
t12-13/SegmentTreeDemo ~ arr = [3,8,6,7,-2,-8,4,9], query(1,6) ~ 15 ~ Each node holds the sum of its range. ~ tree:27,24,3,11,13,-10,13,3,8,6,7,-2,-8,4,9
t12-14/BigIntegerDemo ~ 30! ~ 265252859812191058636308480000000 ~ Far beyond the range of long. ~ -
t12-15/BigDecimalDemo ~ 0.04 - 0.03 ~ 0.01 ~ double gives 0.010000000000000002. ~ -
t13-1/LevelOrder ~ root = [3,9,20,null,null,15,7] ~ [[3],[9,20],[15,7]] ~ One list per level, left to right. ~ tree:3,9,20,null,null,15,7
t13-2/AveragesAndSuccessor ~ root = [3,9,20,null,null,15,7] ~ [3.0, 14.5, 11.0] ~ One average per level. ~ tree:3,9,20,null,null,15,7
t13-3/Zigzag ~ root = [1,2,3,4,5,6,7] ~ [[1],[3,2],[4,5,6,7]] ~ The direction flips on every level. ~ tree:1,2,3,4,5,6,7
t13-4/NextPointers ~ root = [1,2,3,4,5,6,7] ~ 1, then 2->3, then 4->5->6->7 ~ Set each node's next to its right neighbour, or null. ~ tree:1,2,3,4,5,6,7
t13-5/RightSideView ~ root = [1,2,3,null,5,null,4] ~ [1,3,4] ~ The last node of every level. ~ tree:1*,2,3*,null,5,null,4*
t13-6/Cousins ~ root = [1,2,3,null,4,null,5], x = 5, y = 4 ~ true ~ Same depth, different parents. ~ tree:1,2,3,null,4*,null,5*
t13-7/Symmetric ~ root = [1,2,2,3,4,4,3] ~ true ~ The left side mirrors the right. ~ tree:1,2,2,3,4,4,3 = symmetric && tree:1,2,2,null,3,null,3 = not symmetric
t13-8/DepthFirst ~ root = [10,20,12,15,13] ~ pre 10 20 15 13 12, in 15 20 13 10 12, post 15 13 20 12 10 ~ All three from one recursion. ~ tree:10,20,12,15,13
t13-9/Diameter ~ root = [1,2,3,4,5] ~ 3 ~ The path 4, 2, 1, 3 has 3 edges. It need not pass through the root. ~ tree:1*,2*,3*,4*,5
t13-10/InvertTree ~ root = [4,2,7,1,3,6,9] ~ [4,7,2,9,6,3,1] ~ Mirror the whole tree. ~ tree:4,2,7,1,3,6,9 = input && tree:4,7,2,9,6,3,1 = output
t13-11/MaxDepth ~ root = [3,9,20,null,null,15,7] ~ 3 ~ Count nodes on the longest root-to-leaf path. ~ tree:3*,9,20*,null,null,15*,7
t13-12/SortedArrayToBst ~ nums = [-10,-3,0,5,9] ~ root 0, then -10 and 5 ~ Heights of the two subtrees differ by at most 1. ~ arr:-10,-3,0*,5,9 = input && tree:0,-10,5,null,-3,null,9 = output
t13-13/Flatten ~ root = [1,2,5,3,4,null,6] ~ 1 2 3 4 5 6 ~ Use right pointers only, in pre-order. ~ tree:1,2,5,3,4,null,6 = input && list:1,2,3,4,5,6 = output (right pointers)
t13-14/ValidateBst ~ root = [5,1,7,null,null,4,8] ~ false ~ 4 is in the right subtree of 5 but is smaller than 5. ~ tree:5,1,7,null,null,4*,8
t13-15/LowestCommonAncestor ~ p = 5, q = 1 ~ 3 ~ The deepest node that has both below it. A node counts as its own ancestor. ~ tree:3*,5,1,6,2,0,8,null,null,7,4
t13-16/KthSmallest ~ root = [5,3,6,2,4,null,null,1], k = 3 ~ 3 ~ The sorted order is 1 2 3 4 5 6. ~ tree:5,3*,6,2,4,null,null,1
t13-17/BuildTree ~ preorder = [3,9,20,15,7], inorder = [9,3,15,20,7] ~ the tree below ~ Values are all different. ~ tree:3,9,20,null,null,15,7
t13-18/SerializeTree ~ root = [1,2,3,null,null,4,5] ~ 1,2,null,null,3,4,null,null,5,null,null ~ Rebuilding from the list gives the same tree. ~ tree:1,2,3,null,null,4,5
t13-19/PathSum ~ target = 22 ~ true ~ 5 + 4 + 11 + 2 = 22, ending at a leaf. ~ tree:5*,4*,8,11*,null,13,4,7,2*,null,null,null,1
t13-20/SumRootToLeaf ~ root = [4,9,0,5,1] ~ 1026 ~ 495 + 491 + 40. ~ tree:4,9,0,5,1
t13-21/MaxPathSum ~ root = [-10,9,20,null,null,15,7] ~ 42 ~ 15 + 20 + 7. The path may skip the root. ~ tree:-10,9,20*,null,null,15*,7*
t13-22/PathArray ~ arr = [3,9,12,8] ~ true ~ It must run from the root all the way to a leaf; [3,9,12] is false. ~ tree:3*,5,9*,null,null,10,12*,16,null,8*
t13-23/CountPaths ~ sum = 3 ~ 4 ~ A path may start and end anywhere, going downwards. ~ tree:1,3,2,null,null,1,3,11,null,2,null,null,null,null,2,16
t13-24/AllPaths ~ target = 22 ~ [[5,4,11,2],[5,8,4,5]] ~ Every path must end at a leaf. ~ tree:5,4,8,11,null,13,4,7,2,null,null,5,1
t13-25/LevelOnePractice ~ root = [10,4,6,1,3] ~ children-sum property: true ~ Each parent equals the sum of its children. ~ tree:10,4,6,1,3
t13-26/DfsStack ~ root = [12,3,9,5,6,18,null,null,null,4] ~ [12,3,5,6,4,9,18] ~ Pre-order without recursion. ~ tree:12,3,9,5,6,18,null,null,null,4
t14-1/TraceSearch ~ arr below, target = 36 ~ index 8 ~ The middle goes 11, 20, 36. ~ arr:2,4,6,9,11*,12,14,20*,36*,48
t14-2/CountSteps ~ n = 1,000,000 ~ linear 1,000,000 steps, binary 20 ~ Halving grows very slowly. ~ -
t14-3/BinarySearch ~ target = 22 ~ 10 ~ Return -1 when the value is absent. ~ arr:-18,-12,-4,0,2,3,4,15,16,18,22*,45,89
t14-4/OrderAgnosticBS ~ arr = [90,75,18,12,6,4,3,1], target = 75 ~ 1 ~ This array is in descending order. ~ arr:90,75*,18,12,6,4,3,1
t15-1/PeakElement ~ nums = [0,2,5,9,7,4,1] ~ 3 ~ Return the index of any peak, in O(log n). ~ bars:0,2,5,9*,7,4,1
t15-2/CeilingTrace ~ target = 15 ~ 16 ~ The ceiling is the smallest value that is at least the target. ~ arr:2,3,5,9,14,16*,18
t15-3/FloorByScan ~ target = 15 ~ 14 ~ The floor is the largest value that is at most the target. ~ arr:2,3,5,9,14*,16,18
t15-4/CeilingFloor ~ target = 4 ~ ceiling index 2, floor index 1 ~ -1 means there is none. ~ arr:2,3*,5*,9,14,16,18
t15-5/SmallestLetter ~ letters = [c,f,j], target = 'j' ~ 'c' ~ Nothing is bigger than j, so wrap to the start. ~ arr:c*,f,j
t15-6/FirstAndLastPosition ~ nums = [5,7,7,7,7,8,8,10], target = 7 ~ [1,4] ~ Return [-1,-1] when absent. O(log n). ~ arr:5,7*,7,7,7*,8,8,10
t15-7/InfiniteArray ~ target = 10 ~ 4 ~ You may not use the array's length to set the search range. ~ arr:3,5* ,7,9,10*,90,100,130,140,160,170
t15-8/MountainPeak ~ arr = [1,2,3,5,7,6,3,2] ~ 4 ~ Values rise, then fall. ~ bars:1,2,3,5,7*,6,3,2
t15-9/FindInMountain ~ arr = [1,2,3,4,5,3,1], target = 3 ~ 2 ~ 3 appears twice; return the smaller index. ~ bars:1,2,3*,4,5,3,1
t15-11/RotatedSearch ~ nums = [4,5,6,7,0,1,2], target = 0 ~ 4 ~ Return -1 when absent. ~ arr:4,5,6,7,0*,1,2
t15-12/RotatedDuplicates ~ arr = [2,9,2,2,2] ~ pivot index 1 ~ The pivot is the largest value before the drop. ~ arr:2,9*,2,2,2
t15-13/RotationCount ~ arr = [15,18,2,3,6,12] ~ 2 ~ The sorted array was rotated twice to the right. ~ arr:15*,18*,2,3,6,12
t15-15/SplitArray ~ nums = [7,2,5,10,8], m = 2 ~ 18 ~ Split into [7,2,5] and [10,8]. Each piece is contiguous. ~ arr:7,2,5,10*,8*
t16-1/RowColMatrix ~ target = 37 ~ [2,2] ~ Every row and every column is sorted. ~ mat:10,20,30,40/15,25,35,45/28,29,37*,49/33,34,38,50
t16-2/SortedMatrix ~ target = 14 ~ [3,1] ~ Reading row by row gives one sorted list. ~ mat:1,2,3,4/5,6,7,8/9,10,11,12/13,14*,15,16
t16-5/BubbleSort ~ arr = [3,1,5,4,2] ~ [1,2,3,4,5] ~ Stop early when a pass makes no swap. ~ arr:3,1,5,4,2 = before && arr:1,3,4,2,5* = after pass 1
t16-6/SelectionSort ~ arr = [4,5,1,2,3] ~ [1,2,3,4,5] ~ Select the largest and swap it to the end. ~ arr:4,5*,1,2,3 = before && arr:4,3,1,2,5* = after pass 1
t16-7/InsertionSort ~ arr = [5,3,4,1,2] ~ [1,2,3,4,5] ~ The left part is always sorted. ~ arr:5,3*,4,1,2 = before && arr:3*,5,4,1,2 = after step 1
t17-2/LinearSearch ~ nums = [23,45,1,2,8,19,-3], target = 19 ~ index 5 ~ Return -1 when absent. ~ arr:23,45,1,2,8,19*,-3
t17-3/SearchInStrings ~ name = "Kunal", target = 'u' ~ true ~ Check each character. ~ arr:K,u*,n,a,l
t17-4/SearchInRange ~ target = 3, start = 1, end = 4 ~ 3 ~ Only indexes 1 to 4 are checked. ~ arr:18,12*,-7*,3*,14*,28
t17-5/FindMin ~ arr = [18,12,-7,3,14,28] ~ -7 ~ The array is not sorted. ~ arr:18,12,-7*,3,14,28
t17-6/SearchIn2DArray ~ target = 34 ~ [2,2] ~ Rows can have different lengths. The maximum is 99. ~ mat:23,4,1/18,12,3,9/78,99,34*,56/18,12
t17-7/EvenDigits ~ nums = [12,345,2,6,7896] ~ 2 ~ 12 and 7896 have an even number of digits. ~ arr:12*,345,2,6,7896*
t17-8/RichestCustomer ~ accounts = [[1,5],[7,3],[3,5]] ~ 10 ~ Row sums are 6, 10 and 8. ~ mat:1,5/7*,3*/3,5
t17-9/CycleSort ~ arr = [3,5,2,1,4] ~ [1,2,3,4,5] ~ Value v belongs at index v - 1. ~ arr:3,5,2,1,4 = before && arr:1,2,3,4,5 = after
t17-10/CyclicSort ~ arr = [5,4,3,2,1] ~ sorted with 2 swaps, 7 loop steps ~ There are never more than N - 1 swaps. ~ arr:5*,4,3,2,1*
t17-11/MissingNumber ~ nums = [4,0,2,1] ~ 3 ~ The values are distinct and lie in 0..N. ~ arr:4,0,2,1
t17-12/FindAllMissing ~ nums = [4,3,2,7,8,2,3,1] ~ [5,6] ~ Values are 1..N. Use no extra array. ~ arr:4,3,2,7,8,2,3,1
t17-13/FindDuplicate ~ nums = [1,3,4,2,2] ~ 2 ~ N + 1 values in 1..N, so one must repeat. ~ arr:1,3,4,2*,2*
t17-14/FindAllDuplicates ~ nums = [4,3,2,7,8,2,3,1] ~ [3,2] ~ Each value appears once or twice. ~ arr:4,3*,2*,7,8,2*,3*,1
t17-15/SetMismatch ~ nums = [1,2,2,4] ~ [2,3] ~ Return [duplicated, missing]. ~ arr:1,2*,2*,4
t17-16/MissingPositive ~ nums = [3,4,-1,1] ~ 2 ~ O(n) time and O(1) extra space. ~ arr:3,4,-1,1
"""

E = {}
for _line in DATA.strip().split("\n"):
    _key, *_rest = [x.strip() for x in _line.split(" ~ ")]
    assert len(_rest) == 4, _line
    E[_key] = _rest


def _svg(width, height, body, label):
    return ('<svg class="dg" viewBox="0 0 %d %d" style="width:%dpx" role="img" aria-label="%s">%s</svg>'
            % (width, height, width, html.escape(label), body))


def _box(x, y, w, h, value):
    hot = value.endswith("*") and len(value) > 1
    value = value[:-1] if hot else value
    cls = "hot" if hot else "wall" if value == "#" else "cell"
    return '<rect class="%s" x="%d" y="%d" width="%d" height="%d" rx="4"/><text x="%d" y="%d">%s</text>' % (
        cls, x, y, w, h, x + w // 2, y + h // 2 + 5, "" if value == "#" else html.escape(value))


def _array(data):
    items = [v.strip() for v in data.split(",")]
    w = max(38, 9 * max(len(v) for v in items) + 14)
    body = "".join(_box(2 + i * w, 2, w - 4, 34, v) + '<text class="sm" x="%d" y="50">%d</text>' % (
        i * w + w // 2, i) for i, v in enumerate(items))
    return _svg(len(items) * w, 56, body, "array " + data)


def _matrix(data):
    rows = [[v.strip() for v in r.split(",")] for r in data.split("/")]
    size = 34
    body = "".join(_box(2 + c * size, 2 + r * size, size - 3, size - 3, v)
                   for r, row in enumerate(rows) for c, v in enumerate(row))
    return _svg(max(map(len, rows)) * size + 2, len(rows) * size + 2, body, "grid")


def _list(data):
    data, _, back = data.partition("@")
    items = [v.strip() for v in data.split(",")]
    w, gap = 40, 26
    end = len(items) * (w + gap)
    body = ""
    for i, v in enumerate(items):
        x = 2 + i * (w + gap)
        body += _box(x, 4, w, 32, v)
        if i < len(items) - 1 or not back:
            body += '<path class="edge" d="M%d 20h%dm-7-5l7 5-7 5"/>' % (x + w, gap - 4)
    if back:
        last = 2 + (len(items) - 1) * (w + gap) + w // 2
        to = 2 + int(back) * (w + gap) + w // 2
        body += '<path class="edge" d="M%d 36v20H%dV40m-5 7l5-7 5 7"/>' % (last, to)
        return _svg(end, 62, body, "linked list with a cycle")
    body += '<text class="sm" x="%d" y="24">null</text>' % (end + 8)
    return _svg(end + 30, 42, body, "linked list " + data)


def _tree(data):
    values = [v.strip() for v in data.split(",")]
    nodes = [{"v": values[0], "d": 0, "kids": [None, None]}]
    queue, i = [nodes[0]], 1
    while i < len(values) and queue:
        parent = queue.pop(0)
        for side in (0, 1):
            if i < len(values) and values[i] != "null":
                child = {"v": values[i], "d": parent["d"] + 1, "kids": [None, None]}
                parent["kids"][side] = child
                nodes.append(child)
                queue.append(child)
            i += 1
    column = [0]

    def place(n, side):
        """In-order columns; a missing sibling leaves half a step so left and right stay visible."""
        if n is None:
            return
        left, right = n["kids"]
        place(left, 0)
        if left is None and right is not None:
            column[0] += 0.5
        n["x"] = column[0]
        column[0] += 1
        if right is None and left is not None:
            column[0] += 0.5
        place(right, 1)

    place(nodes[0], 0)
    step, level = 34, 56
    pos = lambda n: (int(22 + n["x"] * step), 20 + n["d"] * level)
    edges = "".join('<path class="edge" d="M%d %dL%d %d"/>' % (pos(n) + pos(k))
                    for n in nodes for k in n["kids"] if k)
    circles = ""
    for n in nodes:
        x, y = pos(n)
        hot = n["v"].endswith("*") and len(n["v"]) > 1
        circles += '<circle class="%s" cx="%d" cy="%d" r="16"/><text x="%d" y="%d">%s</text>' % (
            "hot" if hot else "cell", x, y, x, y + 5, html.escape(n["v"].rstrip("*") or "*"))
    width = int(44 + (column[0] - 1) * step)
    return _svg(max(width, 44), 40 + max(n["d"] for n in nodes) * level, edges + circles, "tree " + data)


def _bars(data):
    items = [v.strip() for v in data.split(",")]
    values = [int(v.rstrip("*")) for v in items]
    unit, w = 130 / max(values), 38
    body = ""
    for i, (raw, v) in enumerate(zip(items, values)):
        h = max(int(v * unit), 2)
        body += '<rect class="%s" x="%d" y="%d" width="%d" height="%d"/><text class="sm" x="%d" y="162">%d</text>' % (
            "hot" if raw.endswith("*") else "cell", i * w + 2, 146 - h, w - 4, h, i * w + w // 2, v)
    return _svg(len(items) * w, 168, body, "histogram " + data)


KINDS = {"arr": _array, "mat": _matrix, "list": _list, "tree": _tree, "bars": _bars}


def diagrams(spec):
    out = ""
    if spec == "-":
        return out
    for part in spec.split(" && "):
        part, _, caption = part.partition(" = ")
        kind, _, data = part.partition(":")
        out += '<figure>%s%s</figure>' % (
            KINDS[kind](data), "<figcaption>%s</figcaption>" % html.escape(caption) if caption else "")
    return '<div class="figs">%s</div>' % out


def question(key, statement):
    given, result, why, spec = E[key]  # KeyError = a program without a question
    return ('<p class="stmt">%s</p>%s<h4>Example</h4><dl><dt>Input</dt><dd>%s</dd><dt>Output</dt><dd>%s</dd></dl>'
            '<p>%s</p>' % (html.escape(statement), diagrams(spec), html.escape(given), html.escape(result),
                           html.escape(why)))
