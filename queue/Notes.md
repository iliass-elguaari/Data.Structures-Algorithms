# Queues

## Idea
- **FIFO**: first in, first out. Like a line at Tim Hortons.
- Operations: `enqueue(v)` (add at the back), `dequeue()` (remove from the front), `front()`, `size()`, `isEmpty()`.

## Built on a singly linked list
- **Enqueue at the tail, dequeue at the head.**
  - `enqueue` = `addLast` (O(1) because we keep a tail pointer)
  - `dequeue` = `removeFirst` (O(1))
- The other way round breaks: dequeue would be `removeLast`, which is O(n) since a node doesn't know the one before it.

## Array version: circular buffer
- Keep `front` and `size`. The back is at `(front + size) % capacity`.
- Wrapping around with `%` means you never shift elements, so both operations are O(1).
- When it's full, copy into a bigger array starting from `front`.

## Uses
- Printer jobs, requests waiting for a server, BFS on a graph or tree (visit level by level).

## Stack vs queue
| | Stack | Queue |
|---|---|---|
| Order | LIFO | FIFO |
| Add | push (top) | enqueue (back) |
| Remove | pop (top) | dequeue (front) |
| Linked list ends | both at the head | add at tail, remove at head |
