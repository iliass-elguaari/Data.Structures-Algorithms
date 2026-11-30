# Stacks

## Idea
- **LIFO**: last in, first out. Like a pile of plates: you only touch the top.
- Operations: `push(v)`, `pop()`, `peek()` (look without removing), `size()`, `isEmpty()`.

## Built on a singly linked list
- Put the **top of the stack at the head** of the list.
- `push` = `addFirst`, `pop` = `removeFirst`. Both O(1).
- If the top were at the tail, `pop` would be `removeLast`, which is O(n) in a singly linked list. So the head is the right end.

## Array version (for comparison)
- Keep an index `top`. Push writes at `top++`, pop reads at `--top`.
- O(1) too, but needs resizing (double the array when full, amortized O(1)).

## Uses
- Undo history, the call stack, back button in a browser.
- **Balanced brackets**: push every opening bracket; on a closing bracket, pop and check it matches. At the end the stack must be empty.
  - `"([)]"` fails: `)` pops `[`, which doesn't match.
  - `"(()"` fails: one `(` is left on the stack.
- Evaluating postfix expressions (`3 4 + 2 *` = 14): push numbers, on an operator pop two and push the result.

## Errors
- `pop`/`peek` on an empty stack should throw (`EmptyStackException`), not return null.
