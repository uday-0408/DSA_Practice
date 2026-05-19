class LT_1456:
    def maxVowels(self, s: str, k: int) -> int:
        vowels='aeiou'
        max_vowels = 0
        for i in range(len(s)):
            if i+k > len(s):
                break
            sub_str = s[i:i+k]
            count = 0
            for c in sub_str:
                if c in vowels:
                    count += 1
            if count > max_vowels:
                max_vowels = count
        return max_vowels
    
print("HEllo")

        