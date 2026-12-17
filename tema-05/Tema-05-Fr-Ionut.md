# Tema 5 : Calculator fara trunchiere
Codul sursa este in `calculator.c`.
## Iesiri
- Pentru `a = 5, b = -2`:
```text
suma = 3
produs = -10
media = 1.5
```
- Pentru `a = 7, b = 4`:
```text
suma = 11
produs = 28
media = 5.5
```
## Explicați exact cum evitați împărțirea întreagă care ar transforma 1,5 în 1:

In C, `(a + b) / 2` imparte doi intregi si taie zecimalele (de exemplu `3 / 2` ar da `1` in loc de `1.5`). Folosind `2.0` (literal in virgula mobila) si `%.1f`, impartirea se face in virgula mobila si se pastreaza zecimala `.5`.