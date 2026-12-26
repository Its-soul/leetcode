from collections import Counter
class Solution(object):
    def toggleLightBulbs(self, bulbs):
        count= Counter(bulbs)
        res=[]
        for i, j in count.items():
            if j % 2==1:
                res.append(i)
        res.sort()
        return res
        