#!/usr/bin/env python3
# NOTE: it is recommended to use this even if you don't understand the following code.

import sys

# uncomment the two following lines if you want to read/write from files
sys.stdin = open('input.txt')
# sys.stdout = open('output.txt', 'w')

N, L, K = map(int, input().strip().split())

X = list(map(int, input().strip().split()))

p = 0


# INSERT YOUR CODE HERE

print(N,L,K,X)

for i in range(N-1):
    # poss_macchina_parcheggiata
    attuale = X[i]
    piu = X[i+1]

    attuale = attuale + K

    distanza_macchine = piu - attuale

    if distanza_macchine > K:
        print(f"affianco a macchina {i}")
        p = attuale + (distanza_macchine//2)
        print("attuale",attuale,"piu",piu,(attuale+piu//2))



print(p)

sys.stdout.close()
