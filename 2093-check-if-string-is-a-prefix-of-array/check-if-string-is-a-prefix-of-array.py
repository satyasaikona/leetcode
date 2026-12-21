class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        k=""
        for word in words:
            k+=word
            if(k==s):
                return True
        return False