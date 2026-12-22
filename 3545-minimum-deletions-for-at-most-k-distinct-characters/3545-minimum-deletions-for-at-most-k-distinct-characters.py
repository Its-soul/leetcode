class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        freq = {}
        for char in s:
            freq[char] = freq.get(char, 0) + 1
        
        sorted_freq = sorted(freq.values())
        n = len(sorted_freq)
        return sum(sorted_freq[i] for i in range(n - k)) 
      