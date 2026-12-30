class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        c=Counter(arr)
        arr=[s for s in arr if c[s]==1]
        return k<=len(arr) and arr[k-1] or ''  