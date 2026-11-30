# Queues

- FIFO = first in, first out
- like a line, first person there gets served first
- enqueue (add at the back), dequeue (remove from the front), front (look at the first one)

## using a linked list
- add at the **tail**, remove from the **head**
- enqueue = addLast (O(1) because we have a tail pointer)
- dequeue = removeFirst (O(1))
- the other way around doesn't work well, removing from the tail is O(n)

## using an array (circular)
- keep the index of the front and the size
- back of the queue is at (front + size) % capacity
- the % makes it wrap around so you never have to shift stuff

## where it's used
- printer queue, requests waiting on a server, BFS (go level by level)

## stack vs queue
- stack: LIFO, add and remove at the same end
- queue: FIFO, add at one end and remove at the other
