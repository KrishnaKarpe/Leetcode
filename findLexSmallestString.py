# //leetcode question number 1624
class Solution:
    def findLexSmallestString(self, s: str, a: int, b: int) -> str:
        from collections import deque

        def add(s, a):
            return ''.join(
                chr((ord(c) - ord('0') + a) % 10 + ord('0')) if i % 2 == 1 else c
                for i, c in enumerate(s)
            )

        def rotate(s, b):
            return s[-b:] + s[:-b]

        seen = set()
        queue = deque([s])
        smallest = s

        while queue:
            curr = queue.popleft()
            if curr in seen:
                continue
            seen.add(curr)
            smallest = min(smallest, curr)

            added = add(curr, a)
            rotated = rotate(curr, b)

            if added not in seen:
                queue.append(added)
            if rotated not in seen:
                queue.append(rotated)

        return smallest