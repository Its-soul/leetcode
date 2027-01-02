# class Solution(object):
#     def secondHighest(self, s):
#         sets = set()
#         for i in s:
#             if i.isdigit():
#                 sets.add(int(i))
        
#         if len(sets)<=1:
#             return -1
#         else:
#             sorted_set = sorted(sets)
#             return sorted_set[-2]
                

class Solution(object):
    def secondHighest(self, s):
        count = 0

        for i in "9876543210": 
            if i in s:
                if count == 1: 
                    return int(i)
                count += 1

        return -1