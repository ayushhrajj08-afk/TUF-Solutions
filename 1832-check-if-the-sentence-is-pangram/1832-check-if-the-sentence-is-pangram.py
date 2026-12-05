class Solution(object):
    def checkIfPangram(self, sentence):
        alphab = "abcdefghijklmnopqrstuvwxyz"
        for i in alphab:
            if sentence.count(i) < 1:
                return False
        return True
        