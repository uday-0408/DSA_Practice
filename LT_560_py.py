from typing import List
class Solution_560:
    def subarraySum(self, nums: List[int], k: int) -> int:
        count=0
        for i in range(0,len(nums)):
            for j in range(i,len(nums)):
                if sum(nums[i:j+1])==k:
                    count+=1
        return count
nums=[1,1,1]
k=2
solution=Solution_560()
print(solution.subarraySum(nums,k))