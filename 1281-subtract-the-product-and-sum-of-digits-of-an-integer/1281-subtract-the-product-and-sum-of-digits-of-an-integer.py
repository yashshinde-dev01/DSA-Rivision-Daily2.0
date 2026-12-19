class Solution(object):
    def subtractProductAndSum(self, n):
        sum=0
        product=1

        while n>0:
            rem=n%10
            sum=sum+rem
            product=product*rem
            n=n//10
        return product-sum    
