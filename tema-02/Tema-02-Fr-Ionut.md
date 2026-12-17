# Tema 2 : Controlul cifrelor unui identificator
#### Pseudocod
read n
if n == 0 then
```text
    suma = 0
    contor = 1
else
    suma = 0
    contor = 0
    while n > 0 do
        cifra = n mod 10
        suma = suma + cifra
        contor = contor + 1
        n = n div 10
print "suma =", suma, "numar cifre =", contor
```
## Tabel de executie pentru n = 5072
| n (dupa pas) | cifra | suma | contor |
| --- | --- | --- | --- |
| 5072 (start) | - | 0 | 0 |
| 507 | 2 | 2 | 1 |
| 50 | 7 | 9 | 2 |
| 5 | 0 | 9 | 3 |
| 0 | 5 | 14 | 4 |

Rezultat pentru `5072`: `suma = 14`, `numar cifre = 4`.
## Rezultat pentru n = 0 si oprirea buclei
- Pentru `n = 0`, rezultatul explicit este `suma = 0` si `numar cifre = 1`, deoarece `0` are o cifra, iar bucla `while n > 0` nu ar rula deloc.
- Bucla se opreste deoarece la fiecare pas `n` este impartit intreg la 10 (`n div 10`), reducand numarul de cifre pana cand `n` ajunge la `0` si conditia `n > 0` devine falsa.