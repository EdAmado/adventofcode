def getInstructions(string):
    n = len(string)

    for size in range(1, n + 1):
        syllable = ['?'] * size

        for i, char in enumerate(string):
            if char == '?':
                continue

            pos = i % size

            if syllable[pos] != '?' and syllable[pos] != char:
                break

            syllable[pos] = char
        else:
            return size

    return n

with open(".txt", encoding="utf-8") as file:
    nInstructions = 0

    for line in file.read().split():
        nInstructions += getInstructions(line)


    print(nInstructions)