class Solution(object):
    def numIdenticalPairs(self, nums):
        n=len(nums)
        cnt=0
        for i in range(n):
            for j in range(n):
                if nums[i]==nums[j] and i<j:
                    cnt=cnt+1
        return cnt            

        