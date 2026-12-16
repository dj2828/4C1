#!/usr/bin/env python3
# NOTE: it is recommended to use this even if you don't understand the following code.

import sys

# uncomment the two following lines if you want to read/write from files
sys.stdin = open('input.txt')
sys.stdout = open('output.txt', 'w')

N, L, K = map(int, input().strip().split())

X = list(map(int, input().strip().split()))

p = 0


# INSERT YOUR CODE HERE

try:
    buchi = []

    for i in range(N-1):
        # poss_macchina_parcheggiata
        attuale = X[i]
        piu = X[i+1]

        attuale = attuale + K

        buchi.append((attuale, piu))


    def contaMacchine(inizioBuco, fineBuco):
        distanza_buco = fineBuco - inizioBuco
        return distanza_buco//K

    n_macchine_in_buchi = []

    for buco in buchi:
        inizioBuco = buco[0]
        fineBuco = buco[1]

        n_macchine_in_buchi.append(contaMacchine(inizioBuco, fineBuco))

    i_max_n_macchine_in_buchi = n_macchine_in_buchi.index(max(n_macchine_in_buchi))

    buco_da_parcheggiare = buchi[i_max_n_macchine_in_buchi]

    n = buco_da_parcheggiare[1] - buco_da_parcheggiare[0]

    n_buchi_nuovi = {}
    for i in range(n-K):
        buco1 = [buco_da_parcheggiare[0], buco_da_parcheggiare[0]+i]
        buco2 = [buco_da_parcheggiare[0]+i+K, buco_da_parcheggiare[1]]

        n_buchi_nuovi[buco_da_parcheggiare[0]+i]= contaMacchine(buco1[0], buco1[1]) + contaMacchine(buco2[0], buco2[1])

    for key, value in n_buchi_nuovi.items():
        if value == min(n_buchi_nuovi.values()):
            print(key)
            break
except:
    if K%2 == 0:
        print((L//2)-(K//2))
    else:
        print(L//2 - K//2)

sys.stdout.close()
