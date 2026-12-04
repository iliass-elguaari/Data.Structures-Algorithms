# Stacks

- LIFO = last in, first out
- think of a stack of plates, you only take from the top
- push (add on top), pop (take off the top), peek (look at the top without removing)

## using a linked list
- top of the stack = head of the list
- push = addFirst, pop = removeFirst, both O(1)
- don't put the top at the tail, pop would be removeLast which is O(n)

## using an array
- keep an index for the top, push at top++ and pop at --top
- when it's full make a bigger array (double it)

## where it's used
- undo, back button, method calls (the call stack)
- checking brackets: push every opening one, when you see a closing one pop and make sure it matches. at the end the stack has to be empty
  - "([)]" -> fails, ) pops a [
  - "(()" -> fails, one ( left over

pop or peek on an empty stack should throw an exception, not return null

## my handwritten pages
![stacks](pages/stack.jpg)
