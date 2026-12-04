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
- N = 11, front = 7, size = 3 -> next free spot is (7 + 3) % 11 = 10, after that it wraps to 0
- front = rear happens when it's full **and** when it's empty, that's why you also keep the size

## deque (double-ended queue)
- add and remove at both ends: insertFirst, insertLast, removeFirst, removeLast
- use a doubly linked list so every one of those is O(1)

## where it's used
- printer queue, requests waiting on a server, BFS (go level by level)

## stack vs queue
- stack: LIFO, add and remove at the same end
- queue: FIFO, add at one end and remove at the other

## my handwritten pages
![stack, queue and deque](pages/stack-queue-deque.jpg)
![circular queue in an array](pages/circular-queue.jpg)
