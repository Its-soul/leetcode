
class Solution:
    def resultingString(self, s: str) -> str:
        stack = []

        for ch in s:
            if stack:
                last = stack[-1]

                if abs(ord(ch) - ord(last)) == 1 or abs(ord(ch) - ord(last)) == 25:
                    stack.pop()
                    continue

            stack.append(ch)

        return ''.join(stack)
