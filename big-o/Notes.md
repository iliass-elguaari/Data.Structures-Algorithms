# Big-O and Algorithm Analysis

- an algorithm = step by step way to solve a problem in a finite amount of time
- we care about how the running time grows when the input size n gets big
- count primitive operations, then keep only the biggest term and drop the constants

## order (slow growth -> fast growth)
1 < log n < n < n log n < n^2 < n^3 < 2^n < n!

## the three notations
- **big-O (upper bound)**: f(n) is O(g(n)) if f(n) <= c * g(n) for all n >= n0
- **big-Omega (lower bound)**: f(n) is Ω(g(n)) if f(n) >= c * g(n) for all n >= n0
- **big-Theta (tight bound)**: c1 * g(n) <= f(n) <= c2 * g(n), so it's both O and Ω

## proving it (pick c and n0)
- 8n + 3 <= 8n + 3n = 11n for n >= 1 -> O(n)
- 5n^2 + 7n + 2 <= 14n^2 for n >= 1 -> O(n^2)
- 3n^2 + 5n + 7 >= 3n^2 for n >= 1 -> Ω(n^2)
- 5n <= 5n + 9 <= 14n for n >= 1 -> Θ(n)

## loops
- one loop to n -> O(n)
- loop inside a loop, both to n -> O(n^2)
- inner loop runs a fixed 5 times -> still O(n)
- i = i * 2 (or i / 2) each time -> O(log n)
- outer loop to n with an i *= 2 loop inside -> O(n log n)
- prefix averages with a loop to i inside a loop to n -> 1 + 2 + ... + n = O(n^2)

## my handwritten pages
![asymptotic notation](pages/asymptotic-notation.jpg)
![big theta and proofs](pages/big-theta.jpg)
![analysing loops](pages/loop-analysis.jpg)
