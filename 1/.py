# PART 1

with open(".txt", encoding="utf-8") as file:
    dictionary = {}

    for i in file.read().split():
        a = int(i)
        if(dictionary.get(a) == None): 
            dictionary[a] = 1
        else:
            dictionary[a] += 1

    k = sorted(dictionary, key=dictionary.get, reverse=True) # FOR PART 2 REMOVE REVERSE

    print(k[0] * k[1] * k[2])


"""SOLUTION FROM CHATGPT
from collections import Counter

with open(".txt", encoding="utf-8") as file:
    numbers = map(int, file.read().split())

    counter = Counter(numbers)

    most_common = counter.most_common(3)

    print(most_common[0][0] * most_common[1][0] * most_common[2][0])
 """
