class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        w = ""

        for c in words:
            w += c

            if w == s:
                return True

            if len(w) > len(s):
                return False

        return False