# Tema 3 : Raport de latenta
#### Pseudocod
```text
read L
if length(L) == 0 then
    print "FARA DATE"
else
    suma = 0
    max = L[0]
    alerta = false
    for each x in L do
        suma = suma + x
        if x > max then
            max = x
        if x > 30 then
            alerta = true
    media = suma / length(L)
    print "media =", media, "maxim =", max
    if alerta == true then
        print "ALERTA"
    else
        print "Fara alerta"
```
## Trace pentru [14, 18, 41, 12]
| x | suma | max | x > 30? | alerta |
| --- | --- | --- | --- | --- |
| 14 | 14 | 14 | no | false |
| 18 | 32 | 18 | no | false |
| 41 | 73 | 41 | yes | true |
| 12 | 85 | 41 | no | true |

## Rezultate pentru cele trei liste
- `[14, 18, 41, 12]`: `media = 21.25`, `maxim = 41`, **ALERTA** (41 > 30).
- `[]`: **FARA DATE** (lista este goala, evitam impartirea la zero si accesul la primul element).
- `[30]`: `media = 30`, `maxim = 30`, **Fara alerta** (limita permisa este cel mult 30 ms, iar alerta cere strict > 30).