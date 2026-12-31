<h2><a href="https://www.geeksforgeeks.org/problems/target-sum-1626326450/1">Target Sum</a></h2><h3>Difficulty Level : Difficulty: Medium</h3><hr><div class="problems_problem_content__Xm_eO" style="--text-color: var(--problem-text-color);"><p><span style="font-size: 18px;">Given an array of integers<strong> arr[]</strong> and an integer <strong>target</strong>. We need to build an expression<strong>&nbsp;</strong>out of arr[]<strong>&nbsp;</strong>by adding one of the symbols '<strong>+</strong>' or&nbsp; '<strong>-</strong>' before each integer in arr[] and then concatenate all the integers.&nbsp;</span></p><p><span style="font-size: 18px;"><strong>Note :&nbsp;</strong></span><span style="font-size: 14pt;">An expression is considered different from another if the placement of '+' and '-' operators differs, even if the resulting value is the same.<strong>&nbsp;</strong></span></p><p><span style="font-size: 18px;"><strong>Examples :</strong></span></p><pre><span style="font-size: 18px;"><strong>Input:</strong> arr[] = [1, 1, 1, 1, 1], target = 3
<strong>Output: </strong>5<strong>
Explanation: </strong>There are 5 ways to assign symbols to make the sum of arr[] be target 3.
-1 + 1 + 1 + 1 + 1 = 3
+1 - 1 + 1 + 1 + 1 = 3
+1 + 1 - 1 + 1 + 1 = 3
+1 + 1 + 1 - 1 + 1 = 3
+1 + 1 + 1 + 1 - 1 = 3</span>
</pre><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [1, 2, 3], target = 2
<strong>Output: </strong>1<br></span><span style="font-size: 18px;"><strong>Explanation: </strong>There are 1 way to assign symbols to make the sum of arr[] be target 2 (+1 -2 +3). </span></pre></div><br><p><span style=font-size:18px><strong>Topic Tags : </strong><br><code>Dynamic Programming</code>&nbsp;<code>Recursion</code>&nbsp;