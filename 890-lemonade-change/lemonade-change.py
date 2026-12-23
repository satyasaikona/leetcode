class Solution:
    def lemonadeChange(self, bills: list[int]) -> bool:
        f,t=0,0
        for bill in bills:
            if bill is 5:
                f+=1
            elif bill is 10:
                if f == 0:
                    return False
                f-=1
                t+=1
            else:
                if t>0 and f>0:
                    t-=1
                    f-=1
                elif f>=3:
                    f-=3
                else:
                    return False
        return True 