Problem Name: Right-Aligned Decreasing Star Triangle
Pattern:
*****
 ****
  ***
**
*
Mental model
Outer loop = rows
First inner loop = leading spaces
Second inner loop = stars
Table
Row     1  2  3  4  5
Spaces  0  1  2  3  4
Stars   5  4  3  2  1
Formulas
Spaces = row - 1

Stars = totalRows - row + 1
Core lesson
Never assume the star formula is always 2 × row - 1.
The formula depends on the pattern.
For this pattern:
Stars decrease → totalRows - row + 1
For the centered pyramid:
Stars increase by 2 → 2 × row - 1
Problem-solving flow
Pattern
↓
Separate components
↓
Spaces | Stars
↓
Make table
↓
Observe change
↓
Derive formulas
↓
Write loops
↓
Dry run
↓
Run & verify

